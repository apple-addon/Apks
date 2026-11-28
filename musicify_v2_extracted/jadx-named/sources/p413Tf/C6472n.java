package p413Tf;

import p112F3.C1255m;

/* JADX INFO: renamed from: Tf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6472n extends C6475q.b {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6473o f21763g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6472n(C6473o c6473o, C6475q c6475q, CharSequence charSequence) {
        super(c6475q, charSequence);
        this.f21763g = c6473o;
    }

    @Override // p413Tf.C6475q.b
    /* JADX INFO: renamed from: a */
    public final int mo8700a(int i10) {
        return i10 + 1;
    }

    @Override // p413Tf.C6475q.b
    /* JADX INFO: renamed from: b */
    public final int mo8701b(int i10) {
        AbstractC6461c.f fVar = this.f21763g.f21764a;
        CharSequence charSequence = this.f21770c;
        int length = charSequence.length();
        C1255m.m2208v(i10, length);
        while (i10 < length) {
            if (fVar.mo8694c(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
