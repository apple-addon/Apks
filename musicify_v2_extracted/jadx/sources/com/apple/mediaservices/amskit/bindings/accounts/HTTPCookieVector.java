package com.apple.mediaservices.amskit.bindings.accounts;

import Fj.i;
import Fj.k;
import Fj.l;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.UniquePtr;
import p150gi.e;
import p150gi.h;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"vector"})
@Namespace("std")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0006H\u0087 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0087 ¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "allocate", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;", "begin", "()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;", TtmlNode.END, "", "i", "reserve", "(J)V", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "event", "emplaceBack", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)V", "LFj/i;", "asSequence", "()LFj/i;", "Iterator", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Name({"vector<std::unique_ptr<AMSCore::HTTPCookie>>"})
public final class HTTPCookieVector extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @NoOffset
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0000H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "increment", "equalTo", "", "it", "get", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Name({"iterator"})
    public static final class Iterator extends Pointer {
        @Name({"operator =="})
        public final native boolean equalTo(@ByRef Iterator it);

        @Const
        @Name({"operator *"})
        @UniquePtr("AMSCore::HTTPCookie")
        public final native HTTPCookieImpl get();

        @ByRef
        @Name({"operator ++"})
        public final native Iterator increment();
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1", f = "HTTPCookieImpl.kt", l = {BR.drawableResId}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends h implements p<k<? super HTTPCookieImpl>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HTTPCookieVector.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003e  */
        /* JADX WARN: Code duplicated, block: B:13:0x0050 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:14:0x0051). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.L$2
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r1 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator) r1
                java.lang.Object r3 = r5.L$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r3 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.Iterator) r3
                java.lang.Object r4 = r5.L$0
                Fj.k r4 = (Fj.k) r4
                p020ai.r.b(r6)
                goto L51
            L19:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L21:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (Fj.k) r6
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.this
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r1 = r1.begin()
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r3 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.this
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r3 = r3.end()
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L38:
                boolean r6 = r3.equalTo(r1)
                if (r6 != 0) goto L56
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r6 = r3.get()
                r5.L$0 = r4
                r5.L$1 = r3
                r5.L$2 = r1
                r5.label = r2
                fi.a r6 = r4.a(r6, r5)
                if (r6 != r0) goto L51
                return r0
            L51:
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$Iterator r3 = r3.increment()
                goto L38
            L56:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.p
        public final Object invoke(k<? super HTTPCookieImpl> kVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public HTTPCookieVector() {
        allocate();
    }

    private final native void allocate();

    public final i<HTTPCookieImpl> asSequence() {
        return new l(new AnonymousClass1(null));
    }

    @ByVal
    public final native Iterator begin();

    @Name({"emplace_back"})
    public final native void emplaceBack(@ByRef(true) @UniquePtr @Cast({"", "", "std::unique_ptr<AMSCore::HTTPCookie>&&"}) @StdMove HTTPCookieImpl event);

    @ByVal
    public final native Iterator end();

    public final native void reserve(@Cast({"size_t"}) long i10);
}
