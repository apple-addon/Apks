package p058cc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class a extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f37198a;

    /* JADX INFO: renamed from: cc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0451a implements kotlin.coroutines.Continuation<com.apple.android.music.utils.StoreLoc> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p058cc.a f37199a;

        public C0451a(p058cc.a r1) {
                r0 = this;
                r0.<init>()
                r0.f37199a = r1
                return
        }

        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
                r0 = this;
                Xj.c r0 = Nj.Y.f13596a
                Oj.e r0 = Uj.q.f22955a
                return r0
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(java.lang.Object r2) {
                r1 = this;
                com.apple.android.music.utils.StoreLoc r2 = (com.apple.android.music.utils.StoreLoc) r2
                java.lang.String r0 = "FUSE.Android.Download.Url"
                java.lang.String r2 = r2.getValueByKey(r0)
                cc.a r1 = r1.f37199a
                r1.f37198a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p058cc.a f37200a;

        public b(p058cc.a r1) {
                r0 = this;
                r0.<init>()
                r0.f37200a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r7) {
                r6 = this;
                java.lang.String r7 = "android.intent.action.VIEW"
                java.lang.String r0 = "market://details?id="
                cc.a r6 = r6.f37200a
                androidx.fragment.app.t r1 = r6.getActivity()
                java.lang.String r1 = r1.getPackageName()
                androidx.fragment.app.t r2 = r6.getActivity()
                android.content.pm.PackageManager r2 = r2.getPackageManager()
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L6f
                android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L6f
                com.apple.android.music.utils.i r4 = com.apple.android.music.utils.C4153i.f51285a     // Catch: java.lang.Exception -> L6f
                android.content.pm.PackageManager r4 = r3.getPackageManager()     // Catch: java.lang.Throwable -> L2f
                java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Throwable -> L2f
                android.content.pm.InstallSourceInfo r3 = r4.getInstallSourceInfo(r3)     // Catch: java.lang.Throwable -> L2f
                java.lang.String r3 = r3.getInstallingPackageName()     // Catch: java.lang.Throwable -> L2f
                goto L30
            L2f:
                r3 = 0
            L30:
                java.lang.String r4 = "com.android.vending"
                boolean r3 = r4.equals(r3)     // Catch: java.lang.Exception -> L6f
                if (r3 == 0) goto L57
                android.content.Intent r3 = new android.content.Intent     // Catch: java.lang.Exception -> L6f
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6f
                r4.<init>(r0)     // Catch: java.lang.Exception -> L6f
                r4.append(r1)     // Catch: java.lang.Exception -> L6f
                java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L6f
                android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L6f
                r3.<init>(r7, r0)     // Catch: java.lang.Exception -> L6f
                android.content.ComponentName r0 = r3.resolveActivity(r2)     // Catch: java.lang.Exception -> L6f
                if (r0 == 0) goto L9b
                r6.startActivity(r3)     // Catch: java.lang.Exception -> L6f
                goto L9b
            L57:
                android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L6f
                r0.<init>(r7)     // Catch: java.lang.Exception -> L6f
                java.lang.String r3 = r6.f37198a     // Catch: java.lang.Exception -> L6f
                android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Exception -> L6f
                r0.setData(r3)     // Catch: java.lang.Exception -> L6f
                android.content.ComponentName r3 = r0.resolveActivity(r2)     // Catch: java.lang.Exception -> L6f
                if (r3 == 0) goto L9b
                r6.startActivity(r0)     // Catch: java.lang.Exception -> L6f
                goto L9b
            L6f:
                android.content.Intent r0 = new android.content.Intent
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                android.content.res.Resources r4 = r6.getResources()
                r5 = 2132019163(0x7f1407db, float:1.9676653E38)
                java.lang.String r4 = r4.getString(r5)
                r3.append(r4)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                android.net.Uri r1 = android.net.Uri.parse(r1)
                r0.<init>(r7, r1)
                android.content.ComponentName r7 = r0.resolveActivity(r2)
                if (r7 == 0) goto L9b
                r6.startActivity(r0)
            L9b:
                com.apple.android.music.utils.ExtensionsKt.w(r6)
                return
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            cc.a$a r2 = new cc.a$a
            r2.<init>(r1)
            com.apple.android.music.utils.I0.l(r2)
            r2 = 1
            r0 = 2132082733(0x7f15002d, float:1.9805588E38)
            r1.setStyle(r2, r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            super.onCreateView(r2, r3, r4)
            r4 = 2131559464(0x7f0d0428, float:1.8744273E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            android.app.Dialog r3 = r1.getDialog()
            android.view.Window r3 = r3.getWindow()
            r4 = 1
            r3.requestFeature(r4)
            r3 = 2131364658(0x7f0a0b32, float:1.834916E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            cc.a$b r4 = new cc.a$b
            r4.<init>(r1)
            r3.setOnClickListener(r4)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r2 = this;
            super.onResume()
            android.app.Dialog r2 = r2.getDialog()
            android.view.Window r2 = r2.getWindow()
            r0 = -1
            r2.setLayout(r0, r0)
            android.view.WindowManager$LayoutParams r0 = r2.getAttributes()
            r1 = 0
            r0.x = r1
            r0.y = r1
            r2.setAttributes(r0)
            return
    }
}
