package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14889c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f14887a = r2
            r0.f14888b = r1
            r0.f14889c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f14887a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f14889c
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel) r0
            java.lang.Object r3 = r3.f14888b
            java.lang.Long r3 = (java.lang.Long) r3
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.a(r3, r0, r4)
            return
        L11:
            java.lang.Object r4 = r3.f14888b
            W4.h r4 = (W4.h) r4
            android.view.View r4 = r4.f33215a
            r0 = 16908289(0x1020001, float:2.3877232E-38)
            android.view.View r4 = r4.findViewById(r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            androidx.appcompat.widget.SwitchCompat r4 = (androidx.appcompat.widget.SwitchCompat) r4
            boolean r0 = r4.isChecked()
            java.lang.Object r3 = r3.f14889c
            com.apple.android.music.settings.util.AuditToolCheckboxPreference r3 = (com.apple.android.music.settings.util.AuditToolCheckboxPreference) r3
            android.content.Context r3 = r3.f32921a
            boolean r4 = r4.isChecked()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Executing library audit operation repair: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 0
            android.widget.Toast r3 = android.widget.Toast.makeText(r3, r4, r1)
            r3.show()
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            Oa.c r4 = new Oa.c
            r4.<init>(r0)
            r0 = 3000(0xbb8, double:1.482E-320)
            r3.postDelayed(r4, r0)
            return
    }
}
