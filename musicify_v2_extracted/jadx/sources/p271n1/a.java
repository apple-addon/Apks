package p271n1;

import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g<?> f65658b;

    @Override // p082de.AbstractC4927f
    public final boolean H0(c<?> cVar) {
        return cVar == this.f65658b.getKey();
    }

    @Override // p082de.AbstractC4927f
    public final Object O0(h hVar) {
        if (hVar != this.f65658b.getKey()) {
            p234l1.a.b("Check failed.");
        }
        return this.f65658b.getValue();
    }
}
