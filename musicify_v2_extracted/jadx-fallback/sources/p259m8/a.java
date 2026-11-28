package p259m8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.text.style.ClickableSpan {
    @Override // android.text.style.ClickableSpan
    public final void onClick(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r1) {
            r0 = this;
            r0 = 0
            r1.setUnderlineText(r0)
            int r0 = r1.getColor()
            r1.setColor(r0)
            return
    }
}
