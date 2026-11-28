package p024b0;

import E1.M;
import Mf.c;
import android.view.KeyEvent;
import p133g1.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f34338a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:205:0x035e  */
        /* JADX WARN: Multi-variable type inference failed */
        public final N0 a(KeyEvent keyEvent) {
            N0 n10;
            N0 n11 = null;
            if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                long jB = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB, p133g1.a.f58466f)) {
                    n11 = N0.SELECT_LINE_LEFT;
                } else if (p133g1.a.a(jB, p133g1.a.f58467g)) {
                    n11 = N0.SELECT_LINE_RIGHT;
                } else if (p133g1.a.a(jB, p133g1.a.f58464d)) {
                    n11 = N0.SELECT_HOME;
                } else if (p133g1.a.a(jB, p133g1.a.f58465e)) {
                    n11 = N0.SELECT_END;
                }
            } else if (keyEvent.isAltPressed()) {
                long jB2 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB2, p133g1.a.f58466f)) {
                    n11 = N0.LINE_LEFT;
                } else if (p133g1.a.a(jB2, p133g1.a.f58467g)) {
                    n11 = N0.LINE_RIGHT;
                } else if (p133g1.a.a(jB2, p133g1.a.f58464d)) {
                    n11 = N0.HOME;
                } else if (p133g1.a.a(jB2, p133g1.a.f58465e)) {
                    n11 = N0.END;
                }
            }
            if (n11 != null) {
                return n11;
            }
            O0.b bVar = O0.f34330a;
            bVar.getClass();
            N0 n12 = null;
            if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                long jB3 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB3, p133g1.a.f58466f)) {
                    n12 = N0.SELECT_LEFT_WORD;
                } else if (p133g1.a.a(jB3, p133g1.a.f58467g)) {
                    n12 = N0.SELECT_RIGHT_WORD;
                } else if (p133g1.a.a(jB3, p133g1.a.f58464d)) {
                    n12 = N0.SELECT_PREV_PARAGRAPH;
                } else if (p133g1.a.a(jB3, p133g1.a.f58465e)) {
                    n12 = N0.SELECT_NEXT_PARAGRAPH;
                }
            } else if (keyEvent.isCtrlPressed()) {
                long jB4 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB4, p133g1.a.f58466f)) {
                    n12 = N0.LEFT_WORD;
                } else if (p133g1.a.a(jB4, p133g1.a.f58467g)) {
                    n12 = N0.RIGHT_WORD;
                } else if (p133g1.a.a(jB4, p133g1.a.f58464d)) {
                    n12 = N0.PREV_PARAGRAPH;
                } else if (p133g1.a.a(jB4, p133g1.a.f58465e)) {
                    n12 = N0.NEXT_PARAGRAPH;
                } else if (p133g1.a.a(jB4, p133g1.a.f58471k)) {
                    n12 = N0.DELETE_PREV_CHAR;
                } else if (p133g1.a.a(jB4, p133g1.a.f58479t)) {
                    n12 = N0.DELETE_NEXT_WORD;
                } else if (p133g1.a.a(jB4, p133g1.a.f58478s)) {
                    n12 = N0.DELETE_PREV_WORD;
                } else if (p133g1.a.a(jB4, p133g1.a.f58456B)) {
                    n12 = N0.DESELECT;
                }
            } else if (keyEvent.isShiftPressed()) {
                long jB5 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB5, p133g1.a.f58481v)) {
                    n12 = N0.SELECT_LINE_START;
                } else if (p133g1.a.a(jB5, p133g1.a.w)) {
                    n12 = N0.SELECT_LINE_END;
                }
            } else if (keyEvent.isAltPressed()) {
                long jB6 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB6, p133g1.a.f58478s)) {
                    n12 = N0.DELETE_FROM_LINE_START;
                } else if (p133g1.a.a(jB6, p133g1.a.f58479t)) {
                    n12 = N0.DELETE_TO_LINE_END;
                }
            }
            if (n12 != null) {
                return n12;
            }
            c cVar = bVar.f34332a;
            cVar.getClass();
            b bVar2 = new b(keyEvent);
            O0.a aVar = (O0.a) cVar.f12486a;
            if (((Boolean) aVar.invoke(bVar2)).booleanValue() && keyEvent.isShiftPressed()) {
                if (p133g1.a.a(M.b(keyEvent.getKeyCode()), p133g1.a.f58474o)) {
                    n10 = N0.REDO;
                } else {
                    n10 = null;
                }
            } else if (((Boolean) aVar.invoke(new b(keyEvent))).booleanValue()) {
                long jI = p133g1.c.i(keyEvent);
                if (p133g1.a.a(jI, p133g1.a.f58470j) || p133g1.a.a(jI, p133g1.a.f58482x)) {
                    n10 = N0.COPY;
                } else if (p133g1.a.a(jI, p133g1.a.l)) {
                    n10 = N0.PASTE;
                } else if (p133g1.a.a(jI, p133g1.a.f58472m)) {
                    n10 = N0.CUT;
                } else if (p133g1.a.a(jI, p133g1.a.f58469i)) {
                    n10 = N0.SELECT_ALL;
                } else if (p133g1.a.a(jI, p133g1.a.f58473n)) {
                    n10 = N0.REDO;
                } else if (p133g1.a.a(jI, p133g1.a.f58474o)) {
                    n10 = N0.UNDO;
                } else {
                    n10 = null;
                }
            } else if (keyEvent.isCtrlPressed()) {
                n10 = null;
            } else if (keyEvent.isShiftPressed()) {
                long jB7 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB7, p133g1.a.f58466f)) {
                    n10 = N0.SELECT_LEFT_CHAR;
                } else if (p133g1.a.a(jB7, p133g1.a.f58467g)) {
                    n10 = N0.SELECT_RIGHT_CHAR;
                } else if (p133g1.a.a(jB7, p133g1.a.f58464d)) {
                    n10 = N0.SELECT_UP;
                } else if (p133g1.a.a(jB7, p133g1.a.f58465e)) {
                    n10 = N0.SELECT_DOWN;
                } else if (p133g1.a.a(jB7, p133g1.a.f58457C)) {
                    n10 = N0.SELECT_PAGE_UP;
                } else if (p133g1.a.a(jB7, p133g1.a.f58458D)) {
                    n10 = N0.SELECT_PAGE_DOWN;
                } else if (p133g1.a.a(jB7, p133g1.a.f58481v)) {
                    n10 = N0.SELECT_LINE_START;
                } else if (p133g1.a.a(jB7, p133g1.a.w)) {
                    n10 = N0.SELECT_LINE_END;
                } else if (p133g1.a.a(jB7, p133g1.a.f58482x)) {
                    n10 = N0.PASTE;
                } else {
                    n10 = null;
                }
            } else {
                long jB8 = M.b(keyEvent.getKeyCode());
                if (p133g1.a.a(jB8, p133g1.a.f58466f)) {
                    n10 = N0.LEFT_CHAR;
                } else if (p133g1.a.a(jB8, p133g1.a.f58467g)) {
                    n10 = N0.RIGHT_CHAR;
                } else if (p133g1.a.a(jB8, p133g1.a.f58464d)) {
                    n10 = N0.UP;
                } else if (p133g1.a.a(jB8, p133g1.a.f58465e)) {
                    n10 = N0.DOWN;
                } else if (p133g1.a.a(jB8, p133g1.a.f58468h)) {
                    n10 = N0.CENTER;
                } else if (p133g1.a.a(jB8, p133g1.a.f58457C)) {
                    n10 = N0.PAGE_UP;
                } else if (p133g1.a.a(jB8, p133g1.a.f58458D)) {
                    n10 = N0.PAGE_DOWN;
                } else if (p133g1.a.a(jB8, p133g1.a.f58481v)) {
                    n10 = N0.LINE_START;
                } else if (p133g1.a.a(jB8, p133g1.a.w)) {
                    n10 = N0.LINE_END;
                } else if (p133g1.a.a(jB8, p133g1.a.f58477r) || p133g1.a.a(jB8, p133g1.a.f58459E)) {
                    n10 = N0.NEW_LINE;
                } else if (p133g1.a.a(jB8, p133g1.a.f58478s)) {
                    n10 = N0.DELETE_PREV_CHAR;
                } else if (p133g1.a.a(jB8, p133g1.a.f58479t)) {
                    n10 = N0.DELETE_NEXT_CHAR;
                } else if (p133g1.a.a(jB8, p133g1.a.f58455A)) {
                    n10 = N0.PASTE;
                } else if (p133g1.a.a(jB8, p133g1.a.f58483y)) {
                    n10 = N0.CUT;
                } else if (p133g1.a.a(jB8, p133g1.a.f58484z)) {
                    n10 = N0.COPY;
                } else if (p133g1.a.a(jB8, p133g1.a.f58475p)) {
                    n10 = N0.TAB;
                } else {
                    n10 = null;
                }
            }
            return n10;
        }
    }
}
