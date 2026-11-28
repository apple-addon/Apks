package com.apple.android.music.data.emoji;

import Nj.G;
import com.apple.android.music.data.emoji.repository.EmojiRepository;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1", f = "EmojiProvider.kt", l = {BR.heroOverlayTitle, BR.hideDescription, BR.hideDivider, 172, BR.hideSeparator, BR.highlightScale}, m = "invokeSuspend")
public final class EmojiProvider$Companion$initialize$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ EmojiRepository $emojiRepository;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiProvider$Companion$initialize$1(EmojiRepository emojiRepository, Continuation<? super EmojiProvider$Companion$initialize$1> continuation) {
        super(2, continuation);
        this.$emojiRepository = emojiRepository;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmojiProvider$Companion$initialize$1(this.$emojiRepository, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((EmojiProvider$Companion$initialize$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[PHI: r5
      0x0081: PHI (r5v15 java.lang.Object) = (r5v14 java.lang.Object), (r5v0 java.lang.Object) binds: [B:27:0x007e, B:8:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        if (r5 == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
    
        if (r5.importEmojis(false, r4) == r0) goto L38;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
