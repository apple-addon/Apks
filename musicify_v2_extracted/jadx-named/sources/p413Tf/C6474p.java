package p413Tf;

/* JADX INFO: renamed from: Tf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6474p extends C6475q.b {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6475q.a f21765g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6474p(C6475q.a aVar, C6475q c6475q, CharSequence charSequence) {
        super(c6475q, charSequence);
        this.f21765g = aVar;
    }

    @Override // p413Tf.C6475q.b
    /* JADX INFO: renamed from: a */
    public final int mo8700a(int i10) {
        return this.f21765g.f21769a.length() + i10;
    }

    @Override // p413Tf.C6475q.b
    /* JADX INFO: renamed from: b */
    public final int mo8701b(int i10) {
        C6475q.a aVar = this.f21765g;
        int length = aVar.f21769a.length();
        CharSequence charSequence = this.f21770c;
        int length2 = charSequence.length() - length;
        while (i10 <= length2) {
            for (int i11 = 0; i11 < length; i11++) {
                if (charSequence.charAt(i11 + i10) != aVar.f21769a.charAt(i11)) {
                    i10++;
                }
            }
            return i10;
        }
        return -1;
    }
}
