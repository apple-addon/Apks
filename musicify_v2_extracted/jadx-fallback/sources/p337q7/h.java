package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends com.airbnb.epoxy.D<q7.h.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f69505k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.airbnb.epoxy.AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.view.View f69506a;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "itemView"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.f69506a = r2
                return
        }
    }

    public h() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.f69505k = r0
            return
    }

    @Override // com.airbnb.epoxy.D
    public final void C(com.airbnb.epoxy.AbstractC3243u r2) {
            r1 = this;
            q7.h$a r2 = (q7.h.a) r2
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.View r2 = r2.f69506a
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.TextView"
            kotlin.jvm.internal.l.e(r2, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.lang.String r1 = r1.f69505k
            r2.setText(r1)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void i(java.lang.Object r2) {
            r1 = this;
            q7.h$a r2 = (q7.h.a) r2
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.View r2 = r2.f69506a
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.TextView"
            kotlin.jvm.internal.l.e(r2, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.lang.String r1 = r1.f69505k
            r2.setText(r1)
            return
    }
}
