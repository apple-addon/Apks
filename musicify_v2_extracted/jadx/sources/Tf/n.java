package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends q.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f21497g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, q qVar, CharSequence charSequence) {
        super(qVar, charSequence);
        this.f21497g = oVar;
    }

    @Override // Tf.q.b
    public final int a(int i10) {
        return i10 + 1;
    }

    @Override // Tf.q.b
    public final int b(int i10) {
        c.f fVar = this.f21497g.f21498a;
        CharSequence charSequence = this.f21504c;
        int length = charSequence.length();
        F3.m.v(i10, length);
        while (i10 < length) {
            if (fVar.c(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
