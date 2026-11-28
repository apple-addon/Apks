package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends com.airbnb.epoxy.D<Fa.d.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Search2Hint f4160k;
    public java.lang.String l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends com.airbnb.epoxy.AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.widget.TextView f4161a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "itemView"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 2131363594(0x7f0a070a, float:1.8347001E38)
                android.view.View r2 = r2.findViewById(r0)
                android.widget.TextView r2 = (android.widget.TextView) r2
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.f4161a = r2
                return
        }
    }

    public d(com.apple.android.music.mediaapi.models.Search2Hint r1) {
            r0 = this;
            r0.<init>()
            r0.f4160k = r1
            java.lang.String r1 = ""
            r0.l = r1
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.d$a r1 = (Fa.d.a) r1
            r0.J(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.d$a r1 = (Fa.d.a) r1
            r0.L(r1)
            return
    }

    public final void J(Fa.d.a r4) {
            r3 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r4, r0)
            android.widget.TextView r4 = r4.f4161a
            r0 = 0
            java.lang.String r1 = "title"
            if (r4 == 0) goto L2f
            if (r4 == 0) goto L2b
            android.content.Context r0 = r4.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.text.SpannableString r1 = new android.text.SpannableString
            com.apple.android.music.mediaapi.models.Search2Hint r2 = r3.f4160k
            java.lang.String r2 = r2.getDisplayTerm()
            r1.<init>(r2)
            r3.K(r0, r1)
            android.widget.TextView$BufferType r3 = android.widget.TextView.BufferType.SPANNABLE
            r4.setText(r1, r3)
            return
        L2b:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L2f:
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final void K(android.content.Context r6, android.text.SpannableString r7) {
            r5 = this;
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            r1 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r1 = r6.getColor(r1)
            r0.<init>(r1)
            android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r6 = r6.getColor(r2)
            r1.<init>(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            java.lang.String r2 = r5.l
            r3 = 6
            r4 = 0
            int r2 = Gj.A.O(r6, r2, r4, r4, r3)
            java.lang.String r5 = r5.l
            int r5 = r5.length()
            int r5 = r5 + r2
            r3 = -1
            if (r2 <= r3) goto L48
            int r3 = r6.length()
            if (r5 > r3) goto L48
            r3 = 33
            r7.setSpan(r0, r4, r2, r3)
            r7.setSpan(r1, r2, r5, r3)
            int r6 = r6.length()
            r7.setSpan(r0, r5, r6, r3)
        L48:
            return
    }

    public final void L(Fa.d.a r4) {
            r3 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r4, r0)
            android.widget.TextView r4 = r4.f4161a
            r0 = 0
            java.lang.String r1 = "title"
            if (r4 == 0) goto L2f
            if (r4 == 0) goto L2b
            android.content.Context r0 = r4.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.text.SpannableString r1 = new android.text.SpannableString
            com.apple.android.music.mediaapi.models.Search2Hint r2 = r3.f4160k
            java.lang.String r2 = r2.getDisplayTerm()
            r1.<init>(r2)
            r3.K(r0, r1)
            android.widget.TextView$BufferType r3 = android.widget.TextView.BufferType.SPANNABLE
            r4.setText(r1, r3)
            return
        L2b:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L2f:
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            Fa.d$a r1 = (Fa.d.a) r1
            r0.J(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r0 = this;
            r0 = 2131560217(0x7f0d0719, float:1.87458E38)
            return r0
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
            r0 = this;
            Fa.d$a r1 = (Fa.d.a) r1
            r0.L(r1)
            return
    }
}
