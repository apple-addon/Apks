package com.apple.android.music.data.emoji.repository;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.navBarHeight, C13449BR.navTabsHeight, C13449BR.needsInputCode, C13449BR.onClickListener, 319, C13449BR.popular, C13449BR.querySummarizationText, 355}, m24906m = "emit")
public final class EmojiRepositoryImpl$fetchEmoji$2$emit$1 extends AbstractC18775c {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EmojiRepositoryImpl.C123292<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EmojiRepositoryImpl$fetchEmoji$2$emit$1(EmojiRepositoryImpl.C123292<? super T> c123292, Continuation<? super EmojiRepositoryImpl$fetchEmoji$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c123292;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1 for r1v2 'this'  kotlin.coroutines.Continuation
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
        /*
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2<T> r2 = r1.this$0
            r0 = 0
            java.lang.Object r1 = r2.emit(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
