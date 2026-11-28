package Wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.DialogFragment f24833b;

    public /* synthetic */ b(androidx.fragment.app.DialogFragment r1, int r2) {
            r0 = this;
            r0.f24832a = r2
            r0.f24833b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            androidx.fragment.app.DialogFragment r3 = r2.f24833b
            r0 = 0
            int r2 = r2.f24832a
            switch(r2) {
                case 0: goto L17;
                default: goto L8;
            }
        L8:
            r2 = 0
            com.apple.android.music.commerce.fragments.AccountCreationFragment r3 = (com.apple.android.music.commerce.fragments.AccountCreationFragment) r3
            r3.O1(r2, r0)
            java.lang.String r2 = "javascript:Android.pageCancelled()"
            r3.M1(r2)
            com.apple.android.music.utils.ExtensionsKt.w(r3)
            return
        L17:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            Wa.d r3 = (Wa.d) r3
            java.lang.String r1 = r3.f24838b
            if (r1 == 0) goto L51
            java.lang.String r0 = "qrcode_url"
            r2.putString(r0, r1)
            r0 = 2132019655(0x7f1409c7, float:1.9677651E38)
            java.lang.String r0 = r3.getString(r0)
            java.lang.String r1 = "qrcode_title"
            r2.putString(r1, r0)
            r0 = 2132019654(0x7f1409c6, float:1.967765E38)
            java.lang.String r0 = r3.getString(r0)
            java.lang.String r1 = "qrcode_subtitle"
            r2.putString(r1, r0)
            com.apple.android.music.common.QRCodeFragment r0 = new com.apple.android.music.common.QRCodeFragment
            r0.<init>()
            r0.setArguments(r2)
            androidx.fragment.app.G r2 = r3.getParentFragmentManager()
            java.lang.String r3 = "QRCOdeFragment"
            r0.show(r2, r3)
            return
        L51:
            java.lang.String r2 = "url"
            kotlin.jvm.internal.l.m(r2)
            throw r0
    }
}
