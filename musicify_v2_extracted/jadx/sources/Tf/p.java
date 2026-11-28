package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends q.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q.a f21499g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q.a aVar, q qVar, CharSequence charSequence) {
        super(qVar, charSequence);
        this.f21499g = aVar;
    }

    @Override // Tf.q.b
    public final int a(int i10) {
        return this.f21499g.f21503a.length() + i10;
    }

    @Override // Tf.q.b
    public final int b(int i10) {
        q.a aVar = this.f21499g;
        int length = aVar.f21503a.length();
        CharSequence charSequence = this.f21504c;
        int length2 = charSequence.length() - length;
        while (i10 <= length2) {
            for (int i11 = 0; i11 < length; i11++) {
                if (charSequence.charAt(i11 + i10) != aVar.f21503a.charAt(i11)) {
                    i10++;
                }
            }
            return i10;
        }
        return -1;
    }
}
