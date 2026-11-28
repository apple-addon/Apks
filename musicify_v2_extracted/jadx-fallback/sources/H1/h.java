package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends android.text.style.ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.AbstractC7027o f5997a;

    public h(p507z1.AbstractC7027o r1) {
            r0 = this;
            r0.<init>()
            r0.f5997a = r1
            return
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(android.view.View r1) {
            r0 = this;
            z1.o r0 = r0.f5997a
            z1.p r1 = r0.a()
            if (r1 == 0) goto Lb
            r1.a(r0)
        Lb:
            return
    }
}
