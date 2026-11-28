package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0.P0.a f34338a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final p024b0.N0 a(android.view.KeyEvent r7) {
                r6 = this;
                boolean r6 = r7.isShiftPressed()
                r0 = 0
                if (r6 == 0) goto L41
                boolean r6 = r7.isAltPressed()
                if (r6 == 0) goto L41
                int r6 = r7.getKeyCode()
                long r1 = E1.M.b(r6)
                long r3 = p133g1.a.f58466f
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L20
                b0.N0 r0 = p024b0.N0.SELECT_LINE_LEFT
                goto L7a
            L20:
                long r3 = p133g1.a.f58467g
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L2b
                b0.N0 r0 = p024b0.N0.SELECT_LINE_RIGHT
                goto L7a
            L2b:
                long r3 = p133g1.a.f58464d
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L36
                b0.N0 r0 = p024b0.N0.SELECT_HOME
                goto L7a
            L36:
                long r3 = p133g1.a.f58465e
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L7a
                b0.N0 r0 = p024b0.N0.SELECT_END
                goto L7a
            L41:
                boolean r6 = r7.isAltPressed()
                if (r6 == 0) goto L7a
                int r6 = r7.getKeyCode()
                long r1 = E1.M.b(r6)
                long r3 = p133g1.a.f58466f
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L5a
                b0.N0 r0 = p024b0.N0.LINE_LEFT
                goto L7a
            L5a:
                long r3 = p133g1.a.f58467g
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L65
                b0.N0 r0 = p024b0.N0.LINE_RIGHT
                goto L7a
            L65:
                long r3 = p133g1.a.f58464d
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L70
                b0.N0 r0 = p024b0.N0.HOME
                goto L7a
            L70:
                long r3 = p133g1.a.f58465e
                boolean r6 = p133g1.a.a(r1, r3)
                if (r6 == 0) goto L7a
                b0.N0 r0 = p024b0.N0.END
            L7a:
                if (r0 != 0) goto L366
                b0.O0$b r6 = p024b0.O0.f34330a
                r6.getClass()
                boolean r0 = r7.isShiftPressed()
                r1 = 0
                if (r0 == 0) goto Lc6
                boolean r0 = r7.isCtrlPressed()
                if (r0 == 0) goto Lc6
                int r0 = r7.getKeyCode()
                long r2 = E1.M.b(r0)
                long r4 = p133g1.a.f58466f
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto La2
                b0.N0 r1 = p024b0.N0.SELECT_LEFT_WORD
                goto L178
            La2:
                long r4 = p133g1.a.f58467g
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto Lae
                b0.N0 r1 = p024b0.N0.SELECT_RIGHT_WORD
                goto L178
            Lae:
                long r4 = p133g1.a.f58464d
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto Lba
                b0.N0 r1 = p024b0.N0.SELECT_PREV_PARAGRAPH
                goto L178
            Lba:
                long r4 = p133g1.a.f58465e
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L178
                b0.N0 r1 = p024b0.N0.SELECT_NEXT_PARAGRAPH
                goto L178
            Lc6:
                boolean r0 = r7.isCtrlPressed()
                if (r0 == 0) goto L131
                int r0 = r7.getKeyCode()
                long r2 = E1.M.b(r0)
                long r4 = p133g1.a.f58466f
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto Le0
                b0.N0 r1 = p024b0.N0.LEFT_WORD
                goto L178
            Le0:
                long r4 = p133g1.a.f58467g
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto Lec
                b0.N0 r1 = p024b0.N0.RIGHT_WORD
                goto L178
            Lec:
                long r4 = p133g1.a.f58464d
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto Lf8
                b0.N0 r1 = p024b0.N0.PREV_PARAGRAPH
                goto L178
            Lf8:
                long r4 = p133g1.a.f58465e
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L104
                b0.N0 r1 = p024b0.N0.NEXT_PARAGRAPH
                goto L178
            L104:
                long r4 = p133g1.a.f58471k
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L110
                b0.N0 r1 = p024b0.N0.DELETE_PREV_CHAR
                goto L178
            L110:
                long r4 = p133g1.a.f58479t
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L11b
                b0.N0 r1 = p024b0.N0.DELETE_NEXT_WORD
                goto L178
            L11b:
                long r4 = p133g1.a.f58478s
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L126
                b0.N0 r1 = p024b0.N0.DELETE_PREV_WORD
                goto L178
            L126:
                long r4 = p133g1.a.f58456B
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L178
                b0.N0 r1 = p024b0.N0.DESELECT
                goto L178
            L131:
                boolean r0 = r7.isShiftPressed()
                if (r0 == 0) goto L155
                int r0 = r7.getKeyCode()
                long r2 = E1.M.b(r0)
                long r4 = p133g1.a.f58481v
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L14a
                b0.N0 r1 = p024b0.N0.SELECT_LINE_START
                goto L178
            L14a:
                long r4 = p133g1.a.w
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L178
                b0.N0 r1 = p024b0.N0.SELECT_LINE_END
                goto L178
            L155:
                boolean r0 = r7.isAltPressed()
                if (r0 == 0) goto L178
                int r0 = r7.getKeyCode()
                long r2 = E1.M.b(r0)
                long r4 = p133g1.a.f58478s
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L16e
                b0.N0 r1 = p024b0.N0.DELETE_FROM_LINE_START
                goto L178
            L16e:
                long r4 = p133g1.a.f58479t
                boolean r0 = p133g1.a.a(r2, r4)
                if (r0 == 0) goto L178
                b0.N0 r1 = p024b0.N0.DELETE_TO_LINE_END
            L178:
                if (r1 != 0) goto L365
                Mf.c r6 = r6.f34332a
                r6.getClass()
                g1.b r0 = new g1.b
                r0.<init>(r7)
                java.lang.Object r6 = r6.f12486a
                b0.O0$a r6 = (b0.O0.a) r6
                java.lang.Object r0 = r6.invoke(r0)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L1af
                boolean r0 = r7.isShiftPressed()
                if (r0 == 0) goto L1af
                int r6 = r7.getKeyCode()
                long r6 = E1.M.b(r6)
                long r0 = p133g1.a.f58474o
                boolean r6 = p133g1.a.a(r6, r0)
                if (r6 == 0) goto L35e
                b0.N0 r6 = p024b0.N0.REDO
            L1ac:
                r1 = r6
                goto L365
            L1af:
                g1.b r0 = new g1.b
                r0.<init>(r7)
                java.lang.Object r6 = r6.invoke(r0)
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L20f
                long r6 = p133g1.c.i(r7)
                long r0 = p133g1.a.f58470j
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 != 0) goto L20c
                long r0 = p133g1.a.f58482x
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L1d5
                goto L20c
            L1d5:
                long r0 = p133g1.a.l
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L1e0
                b0.N0 r6 = p024b0.N0.PASTE
                goto L1ac
            L1e0:
                long r0 = p133g1.a.f58472m
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L1eb
                b0.N0 r6 = p024b0.N0.CUT
                goto L1ac
            L1eb:
                long r0 = p133g1.a.f58469i
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L1f6
                b0.N0 r6 = p024b0.N0.SELECT_ALL
                goto L1ac
            L1f6:
                long r0 = p133g1.a.f58473n
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L201
                b0.N0 r6 = p024b0.N0.REDO
                goto L1ac
            L201:
                long r0 = p133g1.a.f58474o
                boolean r6 = p133g1.a.a(r6, r0)
                if (r6 == 0) goto L35e
                b0.N0 r6 = p024b0.N0.UNDO
                goto L1ac
            L20c:
                b0.N0 r6 = p024b0.N0.COPY
                goto L1ac
            L20f:
                boolean r6 = r7.isCtrlPressed()
                if (r6 == 0) goto L217
                goto L35e
            L217:
                boolean r6 = r7.isShiftPressed()
                if (r6 == 0) goto L291
                int r6 = r7.getKeyCode()
                long r6 = E1.M.b(r6)
                long r0 = p133g1.a.f58466f
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L231
                b0.N0 r6 = p024b0.N0.SELECT_LEFT_CHAR
                goto L1ac
            L231:
                long r0 = p133g1.a.f58467g
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L23d
                b0.N0 r6 = p024b0.N0.SELECT_RIGHT_CHAR
                goto L1ac
            L23d:
                long r0 = p133g1.a.f58464d
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L249
                b0.N0 r6 = p024b0.N0.SELECT_UP
                goto L1ac
            L249:
                long r0 = p133g1.a.f58465e
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L255
                b0.N0 r6 = p024b0.N0.SELECT_DOWN
                goto L1ac
            L255:
                long r0 = p133g1.a.f58457C
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L261
                b0.N0 r6 = p024b0.N0.SELECT_PAGE_UP
                goto L1ac
            L261:
                long r0 = p133g1.a.f58458D
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L26d
                b0.N0 r6 = p024b0.N0.SELECT_PAGE_DOWN
                goto L1ac
            L26d:
                long r0 = p133g1.a.f58481v
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L279
                b0.N0 r6 = p024b0.N0.SELECT_LINE_START
                goto L1ac
            L279:
                long r0 = p133g1.a.w
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L285
                b0.N0 r6 = p024b0.N0.SELECT_LINE_END
                goto L1ac
            L285:
                long r0 = p133g1.a.f58482x
                boolean r6 = p133g1.a.a(r6, r0)
                if (r6 == 0) goto L35e
                b0.N0 r6 = p024b0.N0.PASTE
                goto L1ac
            L291:
                int r6 = r7.getKeyCode()
                long r6 = E1.M.b(r6)
                long r0 = p133g1.a.f58466f
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2a5
                b0.N0 r6 = p024b0.N0.LEFT_CHAR
                goto L1ac
            L2a5:
                long r0 = p133g1.a.f58467g
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2b1
                b0.N0 r6 = p024b0.N0.RIGHT_CHAR
                goto L1ac
            L2b1:
                long r0 = p133g1.a.f58464d
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2bd
                b0.N0 r6 = p024b0.N0.UP
                goto L1ac
            L2bd:
                long r0 = p133g1.a.f58465e
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2c9
                b0.N0 r6 = p024b0.N0.DOWN
                goto L1ac
            L2c9:
                long r0 = p133g1.a.f58468h
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2d5
                b0.N0 r6 = p024b0.N0.CENTER
                goto L1ac
            L2d5:
                long r0 = p133g1.a.f58457C
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2e1
                b0.N0 r6 = p024b0.N0.PAGE_UP
                goto L1ac
            L2e1:
                long r0 = p133g1.a.f58458D
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2ed
                b0.N0 r6 = p024b0.N0.PAGE_DOWN
                goto L1ac
            L2ed:
                long r0 = p133g1.a.f58481v
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L2f9
                b0.N0 r6 = p024b0.N0.LINE_START
                goto L1ac
            L2f9:
                long r0 = p133g1.a.w
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L305
                b0.N0 r6 = p024b0.N0.LINE_END
                goto L1ac
            L305:
                long r0 = p133g1.a.f58477r
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 != 0) goto L361
                long r0 = p133g1.a.f58459E
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L316
                goto L361
            L316:
                long r0 = p133g1.a.f58478s
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L322
                b0.N0 r6 = p024b0.N0.DELETE_PREV_CHAR
                goto L1ac
            L322:
                long r0 = p133g1.a.f58479t
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L32e
                b0.N0 r6 = p024b0.N0.DELETE_NEXT_CHAR
                goto L1ac
            L32e:
                long r0 = p133g1.a.f58455A
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L33a
                b0.N0 r6 = p024b0.N0.PASTE
                goto L1ac
            L33a:
                long r0 = p133g1.a.f58483y
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L346
                b0.N0 r6 = p024b0.N0.CUT
                goto L1ac
            L346:
                long r0 = p133g1.a.f58484z
                boolean r0 = p133g1.a.a(r6, r0)
                if (r0 == 0) goto L352
                b0.N0 r6 = p024b0.N0.COPY
                goto L1ac
            L352:
                long r0 = p133g1.a.f58475p
                boolean r6 = p133g1.a.a(r6, r0)
                if (r6 == 0) goto L35e
                b0.N0 r6 = p024b0.N0.TAB
                goto L1ac
            L35e:
                r6 = 0
                goto L1ac
            L361:
                b0.N0 r6 = p024b0.N0.NEW_LINE
                goto L1ac
            L365:
                return r1
            L366:
                return r0
        }
    }

    static {
            b0.P0$a r0 = new b0.P0$a
            r0.<init>()
            p024b0.P0.f34338a = r0
            return
    }
}
