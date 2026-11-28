package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f28462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.os.Messenger f28463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.LinkedBlockingDeque<android.os.Message> f28464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zg.F.b f28465d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p108ei.e f28466a;

        public a(p108ei.e r2) {
                r1 = this;
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                r1.<init>(r0)
                r1.f28466a = r2
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r4) {
                r3 = this;
                java.lang.String r0 = "msg"
                kotlin.jvm.internal.l.g(r4, r0)
                int r0 = r4.what
                r1 = 3
                if (r0 != r1) goto L2a
                android.os.Bundle r4 = r4.getData()
                if (r4 == 0) goto L18
                java.lang.String r0 = "SessionUpdateExtra"
                java.lang.String r4 = r4.getString(r0)
                if (r4 != 0) goto L1a
            L18:
                java.lang.String r4 = ""
            L1a:
                ei.e r3 = r3.f28466a
                Uj.d r3 = Nj.H.a(r3)
                Zg.E r0 = new Zg.E
                r2 = 0
                r0.<init>(r4, r2)
                Nj.C1699g.c(r3, r2, r2, r0, r1)
                return
            L2a:
                r4.toString()
                super.handleMessage(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.content.ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Zg.F f28467a;

        public b(Zg.F r1) {
                r0 = this;
                r0.<init>()
                r0.f28467a = r1
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName r3, android.os.IBinder r4) {
                r2 = this;
                Zg.F r2 = r2.f28467a
                java.util.concurrent.LinkedBlockingDeque<android.os.Message> r3 = r2.f28464c
                r3.size()
                android.os.Messenger r3 = new android.os.Messenger
                r3.<init>(r4)
                r2.f28463b = r3
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.concurrent.LinkedBlockingDeque<android.os.Message> r4 = r2.f28464c
                r4.drainTo(r3)
                ei.e r4 = r2.f28462a
                Uj.d r4 = Nj.H.a(r4)
                Zg.G r0 = new Zg.G
                r1 = 0
                r0.<init>(r2, r3, r1)
                r2 = 3
                Nj.C1699g.c(r4, r1, r1, r0, r2)
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName r1) {
                r0 = this;
                Zg.F r0 = r0.f28467a
                r1 = 0
                r0.f28463b = r1
                r0.getClass()
                return
        }
    }

    public F(p108ei.e r2) {
            r1 = this;
            r1.<init>()
            r1.f28462a = r2
            java.util.concurrent.LinkedBlockingDeque r2 = new java.util.concurrent.LinkedBlockingDeque
            r0 = 20
            r2.<init>(r0)
            r1.f28464c = r2
            Zg.F$b r2 = new Zg.F$b
            r2.<init>(r1)
            r1.f28465d = r2
            return
    }

    public static final android.os.Message a(Zg.F r5, java.util.ArrayList r6, int r7) {
            r5.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r6.iterator()
        Lc:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r6.next()
            r1 = r0
            android.os.Message r1 = (android.os.Message) r1
            int r1 = r1.what
            if (r1 != r7) goto Lc
            r5.add(r0)
            goto Lc
        L21:
            java.util.Iterator r5 = r5.iterator()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L2d
            r5 = 0
            goto L58
        L2d:
            java.lang.Object r6 = r5.next()
            boolean r7 = r5.hasNext()
            if (r7 != 0) goto L39
        L37:
            r5 = r6
            goto L58
        L39:
            r7 = r6
            android.os.Message r7 = (android.os.Message) r7
            long r0 = r7.getWhen()
        L40:
            java.lang.Object r7 = r5.next()
            r2 = r7
            android.os.Message r2 = (android.os.Message) r2
            long r2 = r2.getWhen()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L51
            r6 = r7
            r0 = r2
        L51:
            boolean r7 = r5.hasNext()
            if (r7 != 0) goto L40
            goto L37
        L58:
            android.os.Message r5 = (android.os.Message) r5
            return r5
    }

    public final void b(int r4) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.LinkedBlockingDeque<android.os.Message> r1 = r3.f28464c
            r1.drainTo(r0)
            r1 = 0
            r2 = 0
            android.os.Message r4 = android.os.Message.obtain(r2, r4, r1, r1)
            java.lang.String r1 = "obtain(null, messageCode, 0, 0)"
            kotlin.jvm.internal.l.f(r4, r1)
            r0.add(r4)
            ei.e r4 = r3.f28462a
            Uj.d r4 = Nj.H.a(r4)
            Zg.G r1 = new Zg.G
            r1.<init>(r3, r0, r2)
            r3 = 3
            Nj.C1699g.c(r4, r2, r2, r1, r3)
            return
    }
}
