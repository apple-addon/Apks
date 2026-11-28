package p420U1;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import p499Y1.C7888a;
import p499Y1.C7892e;
import p499Y1.C7893f;
import p499Y1.C7895h;

/* JADX INFO: renamed from: U1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6557b implements InterfaceC6555I {

    /* JADX INFO: renamed from: a */
    public final C7893f f22052a;

    /* JADX INFO: renamed from: b */
    public final String f22053b;

    public AbstractC6557b(C7893f c7893f, int i10) {
        this.f22052a = c7893f;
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
        this.f22053b = str;
    }

    @Override // p420U1.InterfaceC6555I
    /* JADX INFO: renamed from: b */
    public final void mo8850b(AbstractC6565j.b bVar, float f10, float f11) {
        int i10 = bVar.f22082b;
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
        C7888a c7888a = new C7888a(new char[0]);
        c7888a.m10358s(C7895h.m10366s(bVar.f22081a.toString()));
        c7888a.m10358s(C7895h.m10366s(str));
        c7888a.m10358s(new C7892e(f10));
        c7888a.m10358s(new C7892e(f11));
        this.f22052a.m10354P(this.f22053b, c7888a);
    }
}
