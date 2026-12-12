int fun1(int n)
{
    int m=0;
    for(int i=0;i<n;i++)
    {
    m+=1;

    }
    return m;
}


int fun3(int n)
{
    int i,j,m=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<i;j++)
        {
            m+=1;
        }
    }
    return m
}

int fun2(int n)
{
    int i,j,m=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            m+=1;
        }
    }
    return m
}


int fun5(int n)
{
int i,m=0;
i=n;
while(i>0)
{
    m=m+1;
    i=i/2;

}
return m;
}

int fun6(int n)
{
    int i,j,k,m=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            for(int k=0;k<n;k++)
            {
                m+=1;
            }
        }
    }
}


int fun4(int n)
{
    int i,m=0;
    i=1;
    while(i<n)
    {
        m+=1;
        i=i*2;
    }
    return m;
}

int fun8(int n)
{
    int i,j,m=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<Math.sqrt(n);j++)
        {
            m+=1;
        }
    }
    return m;
}

int fun7(int n)
{
    int i.j,k,m=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            m+=1;
        }
    }
    for(int i=0;i<n;i++)
    {
        for(k=0;k<n;k++)
        {
            m+=1;
        }
    }
    return m;
}


int fun11(int n)
{
    int i,j,k,m=0;
    for(int i=0;i<n;i++)
    {
        for(int j=1;j<n;j++)
        {
        for(int k=j+1;k<n;k++)
        {
            m+=1;
        }
        }
    }
}


int fun10(int n)
{
    int i,j,k,m=0;
    for(int i=0;i<n;i++)
    {
        for(j=i;j>0;j--)

            {
                m+=i;
            }
    }
}

int fun12(int n)
{
    int i,j=0;m=0;
    for(int i=0;i<n;i++)
    {
        for(;j<n;j++)
        {
            m+=1;
        }
    }
    return m;
}