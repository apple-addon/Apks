package U1;

import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: renamed from: U1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2419b implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y1.f f21775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21776b;

    public AbstractC2419b(Y1.f fVar, int i10) {
        this.f21775a = fVar;
        String str = TtmlNode.START;
        if (i10 != -2) {
            if (i10 == -1) {
                str = TtmlNode.END;
            } else if (i10 == 0) {
                str = TtmlNode.LEFT;
            } else if (i10 == 1) {
                str = TtmlNode.RIGHT;
            }
        }
        this.f21776b = str;
    }

    @Override // U1.I
    public final void b(j.b bVar, float f10, float f11) {
        int i10 = bVar.f21805b;
        String str = TtmlNode.START;
        if (i10 != -2) {
            if (i10 == -1) {
                str = TtmlNode.END;
            } else if (i10 == 0) {
                str = TtmlNode.LEFT;
            } else if (i10 == 1) {
                str = TtmlNode.RIGHT;
            }
        }
        Y1.a aVar = new Y1.a(new char[0]);
        aVar.s(Y1.h.s(bVar.f21804a.toString()));
        aVar.s(Y1.h.s(str));
        aVar.s(new Y1.e(f10));
        aVar.s(new Y1.e(f11));
        this.f21775a.P(this.f21776b, aVar);
    }
}
