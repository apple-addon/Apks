package p558b0;

import android.view.KeyEvent;
import p089E1.C0953M;
import p268Mf.C3723c;
import p649g1.C18621a;
import p649g1.C18622b;
import p649g1.C18623c;

/* JADX INFO: renamed from: b0.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9627P0 {

    /* JADX INFO: renamed from: a */
    public static final a f34865a = new a();

    /* JADX INFO: renamed from: b0.P0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:205:0x035e  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final EnumC9621N0 m13987a(KeyEvent keyEvent) {
            EnumC9621N0 enumC9621N0;
            EnumC9621N0 enumC9621N1 = null;
            if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                long jM1661b = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b, C18621a.f60017f)) {
                    enumC9621N1 = EnumC9621N0.SELECT_LINE_LEFT;
                } else if (C18621a.m24746a(jM1661b, C18621a.f60018g)) {
                    enumC9621N1 = EnumC9621N0.SELECT_LINE_RIGHT;
                } else if (C18621a.m24746a(jM1661b, C18621a.f60015d)) {
                    enumC9621N1 = EnumC9621N0.SELECT_HOME;
                } else if (C18621a.m24746a(jM1661b, C18621a.f60016e)) {
                    enumC9621N1 = EnumC9621N0.SELECT_END;
                }
            } else if (keyEvent.isAltPressed()) {
                long jM1661b2 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b2, C18621a.f60017f)) {
                    enumC9621N1 = EnumC9621N0.LINE_LEFT;
                } else if (C18621a.m24746a(jM1661b2, C18621a.f60018g)) {
                    enumC9621N1 = EnumC9621N0.LINE_RIGHT;
                } else if (C18621a.m24746a(jM1661b2, C18621a.f60015d)) {
                    enumC9621N1 = EnumC9621N0.HOME;
                } else if (C18621a.m24746a(jM1661b2, C18621a.f60016e)) {
                    enumC9621N1 = EnumC9621N0.END;
                }
            }
            if (enumC9621N1 != null) {
                return enumC9621N1;
            }
            C9624O0.b bVar = C9624O0.f34857a;
            bVar.getClass();
            EnumC9621N0 enumC9621N2 = null;
            if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                long jM1661b3 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b3, C18621a.f60017f)) {
                    enumC9621N2 = EnumC9621N0.SELECT_LEFT_WORD;
                } else if (C18621a.m24746a(jM1661b3, C18621a.f60018g)) {
                    enumC9621N2 = EnumC9621N0.SELECT_RIGHT_WORD;
                } else if (C18621a.m24746a(jM1661b3, C18621a.f60015d)) {
                    enumC9621N2 = EnumC9621N0.SELECT_PREV_PARAGRAPH;
                } else if (C18621a.m24746a(jM1661b3, C18621a.f60016e)) {
                    enumC9621N2 = EnumC9621N0.SELECT_NEXT_PARAGRAPH;
                }
            } else if (keyEvent.isCtrlPressed()) {
                long jM1661b4 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b4, C18621a.f60017f)) {
                    enumC9621N2 = EnumC9621N0.LEFT_WORD;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60018g)) {
                    enumC9621N2 = EnumC9621N0.RIGHT_WORD;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60015d)) {
                    enumC9621N2 = EnumC9621N0.PREV_PARAGRAPH;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60016e)) {
                    enumC9621N2 = EnumC9621N0.NEXT_PARAGRAPH;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60022k)) {
                    enumC9621N2 = EnumC9621N0.DELETE_PREV_CHAR;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60031t)) {
                    enumC9621N2 = EnumC9621N0.DELETE_NEXT_WORD;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60030s)) {
                    enumC9621N2 = EnumC9621N0.DELETE_PREV_WORD;
                } else if (C18621a.m24746a(jM1661b4, C18621a.f60007B)) {
                    enumC9621N2 = EnumC9621N0.DESELECT;
                }
            } else if (keyEvent.isShiftPressed()) {
                long jM1661b5 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b5, C18621a.f60033v)) {
                    enumC9621N2 = EnumC9621N0.SELECT_LINE_START;
                } else if (C18621a.m24746a(jM1661b5, C18621a.f60034w)) {
                    enumC9621N2 = EnumC9621N0.SELECT_LINE_END;
                }
            } else if (keyEvent.isAltPressed()) {
                long jM1661b6 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b6, C18621a.f60030s)) {
                    enumC9621N2 = EnumC9621N0.DELETE_FROM_LINE_START;
                } else if (C18621a.m24746a(jM1661b6, C18621a.f60031t)) {
                    enumC9621N2 = EnumC9621N0.DELETE_TO_LINE_END;
                }
            }
            if (enumC9621N2 != null) {
                return enumC9621N2;
            }
            C3723c c3723c = bVar.f34859a;
            c3723c.getClass();
            C18622b c18622b = new C18622b(keyEvent);
            C9624O0.a aVar = (C9624O0.a) c3723c.f12639a;
            if (((Boolean) aVar.invoke(c18622b)).booleanValue() && keyEvent.isShiftPressed()) {
                if (C18621a.m24746a(C0953M.m1661b(keyEvent.getKeyCode()), C18621a.f60026o)) {
                    enumC9621N0 = EnumC9621N0.REDO;
                } else {
                    enumC9621N0 = null;
                }
            } else if (((Boolean) aVar.invoke(new C18622b(keyEvent))).booleanValue()) {
                long jM24754i = C18623c.m24754i(keyEvent);
                if (C18621a.m24746a(jM24754i, C18621a.f60021j) || C18621a.m24746a(jM24754i, C18621a.f60035x)) {
                    enumC9621N0 = EnumC9621N0.COPY;
                } else if (C18621a.m24746a(jM24754i, C18621a.f60023l)) {
                    enumC9621N0 = EnumC9621N0.PASTE;
                } else if (C18621a.m24746a(jM24754i, C18621a.f60024m)) {
                    enumC9621N0 = EnumC9621N0.CUT;
                } else if (C18621a.m24746a(jM24754i, C18621a.f60020i)) {
                    enumC9621N0 = EnumC9621N0.SELECT_ALL;
                } else if (C18621a.m24746a(jM24754i, C18621a.f60025n)) {
                    enumC9621N0 = EnumC9621N0.REDO;
                } else if (C18621a.m24746a(jM24754i, C18621a.f60026o)) {
                    enumC9621N0 = EnumC9621N0.UNDO;
                } else {
                    enumC9621N0 = null;
                }
            } else if (keyEvent.isCtrlPressed()) {
                enumC9621N0 = null;
            } else if (keyEvent.isShiftPressed()) {
                long jM1661b7 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b7, C18621a.f60017f)) {
                    enumC9621N0 = EnumC9621N0.SELECT_LEFT_CHAR;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60018g)) {
                    enumC9621N0 = EnumC9621N0.SELECT_RIGHT_CHAR;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60015d)) {
                    enumC9621N0 = EnumC9621N0.SELECT_UP;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60016e)) {
                    enumC9621N0 = EnumC9621N0.SELECT_DOWN;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60008C)) {
                    enumC9621N0 = EnumC9621N0.SELECT_PAGE_UP;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60009D)) {
                    enumC9621N0 = EnumC9621N0.SELECT_PAGE_DOWN;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60033v)) {
                    enumC9621N0 = EnumC9621N0.SELECT_LINE_START;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60034w)) {
                    enumC9621N0 = EnumC9621N0.SELECT_LINE_END;
                } else if (C18621a.m24746a(jM1661b7, C18621a.f60035x)) {
                    enumC9621N0 = EnumC9621N0.PASTE;
                } else {
                    enumC9621N0 = null;
                }
            } else {
                long jM1661b8 = C0953M.m1661b(keyEvent.getKeyCode());
                if (C18621a.m24746a(jM1661b8, C18621a.f60017f)) {
                    enumC9621N0 = EnumC9621N0.LEFT_CHAR;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60018g)) {
                    enumC9621N0 = EnumC9621N0.RIGHT_CHAR;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60015d)) {
                    enumC9621N0 = EnumC9621N0.UP;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60016e)) {
                    enumC9621N0 = EnumC9621N0.DOWN;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60019h)) {
                    enumC9621N0 = EnumC9621N0.CENTER;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60008C)) {
                    enumC9621N0 = EnumC9621N0.PAGE_UP;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60009D)) {
                    enumC9621N0 = EnumC9621N0.PAGE_DOWN;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60033v)) {
                    enumC9621N0 = EnumC9621N0.LINE_START;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60034w)) {
                    enumC9621N0 = EnumC9621N0.LINE_END;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60029r) || C18621a.m24746a(jM1661b8, C18621a.f60010E)) {
                    enumC9621N0 = EnumC9621N0.NEW_LINE;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60030s)) {
                    enumC9621N0 = EnumC9621N0.DELETE_PREV_CHAR;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60031t)) {
                    enumC9621N0 = EnumC9621N0.DELETE_NEXT_CHAR;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60006A)) {
                    enumC9621N0 = EnumC9621N0.PASTE;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60036y)) {
                    enumC9621N0 = EnumC9621N0.CUT;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60037z)) {
                    enumC9621N0 = EnumC9621N0.COPY;
                } else if (C18621a.m24746a(jM1661b8, C18621a.f60027p)) {
                    enumC9621N0 = EnumC9621N0.TAB;
                } else {
                    enumC9621N0 = null;
                }
            }
            return enumC9621N0;
        }
    }
}
