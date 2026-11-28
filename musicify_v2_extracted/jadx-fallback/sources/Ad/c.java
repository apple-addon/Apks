package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f429d;

    public c(int r1) {
            r0 = this;
            r0.f426a = r1
            switch(r1) {
                case 2: goto Lf;
                default: goto L5;
            }
        L5:
            r0.<init>()
            F.K r1 = F.W.b()
            r0.f427b = r1
            return
        Lf:
            r0.<init>()
            return
    }

    public c(Ad.c r2, java.lang.Class r3) {
            r1 = this;
            r0 = 0
            r1.f426a = r0
            r1.<init>()
            r1.f427b = r2
            r1.f428c = r3
            return
    }

    public c(com.google.android.gms.internal.play_billing.EnumC4810r2 r2, com.google.android.gms.internal.play_billing.EnumC4810r2 r3, com.google.android.gms.internal.play_billing.C4807q2 r4) {
            r1 = this;
            r0 = 3
            r1.f426a = r0
            r1.<init>()
            r1.f427b = r2
            r1.f428c = r3
            r1.f429d = r4
            return
    }

    public java.lang.String a(com.apple.android.music.model.Language r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.getCaption()
            r0.append(r1)
            java.lang.String r1 = " ("
            r0.append(r1)
            boolean r1 = r4.hasDolby()
            java.lang.String r2 = ", "
            java.lang.Object r3 = r3.f429d
            android.content.Context r3 = (android.content.Context) r3
            if (r1 == 0) goto L2a
            r1 = 2132019691(0x7f1409eb, float:1.9677724E38)
            java.lang.String r1 = r3.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L2a:
            boolean r1 = r4.hasStereo()
            if (r1 == 0) goto L3d
            r1 = 2132019693(0x7f1409ed, float:1.9677728E38)
            java.lang.String r1 = r3.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L3d:
            boolean r1 = r4.hasClosedCaptioning()
            if (r1 == 0) goto L50
            r1 = 2132019681(0x7f1409e1, float:1.9677704E38)
            java.lang.String r1 = r3.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L50:
            boolean r1 = r4.hasSDH()
            if (r1 == 0) goto L63
            r1 = 2132019692(0x7f1409ec, float:1.9677726E38)
            java.lang.String r1 = r3.getString(r1)
            r0.append(r1)
            r0.append(r2)
        L63:
            boolean r4 = r4.hasSubtitles()
            if (r4 == 0) goto L76
            r4 = 2132019694(0x7f1409ee, float:1.967773E38)
            java.lang.String r3 = r3.getString(r4)
            r0.append(r3)
            r0.append(r2)
        L76:
            int r3 = r0.length()
            int r3 = r3 + (-1)
            int r4 = r0.length()
            int r4 = r4 + (-2)
            char r1 = r0.charAt(r3)
            r2 = 40
            if (r1 != r2) goto L8d
            r0.deleteCharAt(r3)
        L8d:
            char r3 = r0.charAt(r4)
            r1 = 44
            if (r3 != r1) goto La0
            r0.deleteCharAt(r4)
            r0.deleteCharAt(r4)
            java.lang.String r3 = ")"
            r0.append(r3)
        La0:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            int r0 = r2.f426a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r2 = super.toString()
            return r2
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ClassStack (self-refs: "
            r0.<init>(r1)
            java.lang.Object r1 = r2.f429d
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 != 0) goto L1a
            java.lang.String r1 = "0"
            goto L22
        L1a:
            int r1 = r1.size()
            java.lang.String r1 = java.lang.String.valueOf(r1)
        L22:
            r0.append(r1)
            r1 = 41
            r0.append(r1)
        L2a:
            if (r2 == 0) goto L41
            r1 = 32
            r0.append(r1)
            java.lang.Object r1 = r2.f428c
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.Object r2 = r2.f427b
            Ad.c r2 = (Ad.c) r2
            goto L2a
        L41:
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
