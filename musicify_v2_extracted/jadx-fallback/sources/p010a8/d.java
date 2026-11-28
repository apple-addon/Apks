package p010a8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends androidx.recyclerview.widget.RecyclerView.f<a8.d.b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f28857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.d.a f28858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.view.View f28859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.widget.PopupWindow f28860g;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(p010a8.a r1, android.widget.PopupWindow r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public p338q8.AbstractC6195x7 f28861u;
    }

    public d(android.view.View r1, java.util.ArrayList r2, a8.d.a r3, android.widget.PopupWindow r4) {
            r0 = this;
            r0.<init>()
            r0.f28859f = r1
            r0.f28857d = r2
            r0.f28858e = r3
            r0.f28860g = r4
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            java.util.ArrayList r0 = r0.f28857d
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r3, int r4) {
            r2 = this;
            a8.d$b r3 = (a8.d.b) r3
            java.util.ArrayList r0 = r2.f28857d
            java.lang.Object r4 = r0.get(r4)
            a8.a r4 = (p010a8.a) r4
            q8.x7 r0 = r3.f28861u
            r0.o0(r4)
            q8.x7 r3 = r3.f28861u
            if (r3 == 0) goto L19
            com.apple.android.music.common.views.CustomTextView r0 = r3.f73843Z
            r1 = 1
            r0.setSelected(r1)
        L19:
            android.view.View r0 = r3.f30564d
            a8.c r1 = new a8.c
            r1.<init>(r2, r4)
            r0.setOnClickListener(r1)
            r3.n()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r3, int r4) {
            r2 = this;
            android.content.Context r2 = r3.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r4 = p338q8.AbstractC6195x7.f73840e0
            q8.W2 r4 = androidx.databinding.g.f30585b
            r0 = 2131559384(0x7f0d03d8, float:1.874411E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.w(r2, r0, r3, r1, r4)
            q8.x7 r2 = (p338q8.AbstractC6195x7) r2
            a8.d$b r3 = new a8.d$b
            android.view.View r4 = r2.f30564d
            r3.<init>(r4)
            r3.f28861u = r2
            return r3
    }
}
