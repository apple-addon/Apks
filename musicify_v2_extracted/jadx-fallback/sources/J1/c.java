package J1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends android.text.style.CharacterStyle implements android.text.style.UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X0.f f7857a;

    public c(X0.f r1) {
            r0 = this;
            r0.<init>()
            r0.f7857a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r4) {
            r3 = this;
            if (r4 == 0) goto L63
            X0.i r0 = X0.i.f25382a
            X0.f r3 = r3.f7857a
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L12
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r4.setStyle(r3)
            return
        L12:
            boolean r0 = r3 instanceof X0.j
            if (r0 == 0) goto L5d
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r4.setStyle(r0)
            X0.j r3 = (X0.j) r3
            float r0 = r3.f25383a
            r4.setStrokeWidth(r0)
            float r0 = r3.f25384b
            r4.setStrokeMiter(r0)
            int r0 = r3.f25386d
            r1 = 2
            r2 = 1
            if (r0 != 0) goto L30
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
            goto L3c
        L30:
            if (r0 != r2) goto L35
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L3c
        L35:
            if (r0 != r1) goto L3a
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
            goto L3c
        L3a:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
        L3c:
            r4.setStrokeJoin(r0)
            int r0 = r3.f25385c
            if (r0 != 0) goto L46
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
            goto L52
        L46:
            if (r0 != r2) goto L4b
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto L52
        L4b:
            if (r0 != r1) goto L50
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
            goto L52
        L50:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
        L52:
            r4.setStrokeCap(r0)
            r3.getClass()
            r3 = 0
            r4.setPathEffect(r3)
            return
        L5d:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L63:
            return
    }
}
