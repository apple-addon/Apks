package p010a8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p010a8.a f28855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p010a8.d f28856b;

    public c(p010a8.d r1, p010a8.a r2) {
            r0 = this;
            r0.<init>()
            r0.f28856b = r1
            r0.f28855a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            a8.d r2 = r1.f28856b
            a8.d$a r0 = r2.f28858e
            android.widget.PopupWindow r2 = r2.f28860g
            a8.a r1 = r1.f28855a
            r0.a(r1, r2)
            return
    }
}
