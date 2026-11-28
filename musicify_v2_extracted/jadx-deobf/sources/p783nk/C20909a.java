package p783nk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p721jk.C19575D;
import p721jk.C19604y;
import p721jk.InterfaceC19601v;
import p805ok.C21259f;

/* JADX INFO: renamed from: nk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20909a implements InterfaceC19601v {

    /* JADX INFO: renamed from: a */
    public static final C20909a f67813a = new C20909a();

    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws IOException {
        C20913e c20913e = c21259f.f69112a;
        c20913e.getClass();
        synchronized (c20913e) {
            if (!c20913e.f67860y) {
                throw new IllegalStateException("released");
            }
            if (c20913e.f67859x) {
                throw new IllegalStateException("Check failed.");
            }
            if (c20913e.f67858l) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f64582a;
        }
        C20912d c20912d = c20913e.f67855h;
        C19981l.m26522d(c20912d);
        C19604y client = c20913e.f67848a;
        C19981l.m26525g(client, "client");
        try {
            C20911c c20911c = new C20911c(c20913e, c20913e.f67851d, c20912d, c20912d.m27473a(c21259f.f69117f, c21259f.f69118g, c21259f.f69119h, client.f63108f, !C19981l.m26521c(c21259f.f69116e.f62868b, "GET")).m27494j(client, c21259f));
            c20913e.f67857k = c20911c;
            c20913e.f67846L = c20911c;
            synchronized (c20913e) {
                c20913e.f67858l = true;
                c20913e.f67859x = true;
            }
            if (c20913e.f67845H) {
                throw new IOException("Canceled");
            }
            return C21259f.m28036e(c21259f, 0, c20911c, null, 0, 0, 0, 61).mo26058b(c21259f.f69116e);
        } catch (IOException e10) {
            c20912d.m27475c(e10);
            throw new C20920l(e10);
        } catch (C20920l e11) {
            c20912d.m27475c(e11.f67894b);
            throw e11;
        }
    }
}
