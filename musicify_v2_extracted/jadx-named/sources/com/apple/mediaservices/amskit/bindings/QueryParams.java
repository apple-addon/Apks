package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.library3.librarypin.C13019q;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/URL.hpp"})
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00152\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0007\u001a\u00020\bH\u0082 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\u0004H\u0086 J\u0015\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u000b\u001a\u00020\u0004H\u0087 J\u001d\u0010\r\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u0004H\u0087 J\t\u0010\u000f\u001a\u00020\u0010H\u0087 J\t\u0010\u0011\u001a\u00020\u0010H\u0087 J\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0013H\u0096\u0002¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/QueryParams;", "Lorg/bytedeco/javacpp/Pointer;", "", "Lkotlin/Pair;", "", "<init>", "()V", "allocate", "", "contains", "", "key", "getValue", "emplaceBack", "value", "begin", "Lcom/apple/mediaservices/amskit/bindings/QueryParams$Iterator;", TtmlNode.END, "iterator", "", "Iterator", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"AMSCore::QueryParams"})
public final class QueryParams extends Pointer implements Iterable<Pair<? extends String, ? extends String>>, InterfaceC21665a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/QueryParams$Companion;", "", "<init>", "()V", "fromPairs", "Lcom/apple/mediaservices/amskit/bindings/QueryParams;", "pairs", "", "Lkotlin/Pair;", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final QueryParams fromPairs(Iterable<Pair<String, String>> pairs) {
            C19981l.m26525g(pairs, "pairs");
            QueryParams queryParams = new QueryParams();
            for (Pair<String, String> pair : pairs) {
                queryParams.emplaceBack(pair.component1(), pair.component2());
            }
            return queryParams;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @NoOffset
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0000H\u0087 J\u0013\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0000H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\tH\u0087 ¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/QueryParams$Iterator;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "increment", "equalTo", "", "it", "first", "", "second", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"iterator"})
    public static final class Iterator extends Pointer {
        @Name({"operator =="})
        public final native boolean equalTo(@ByRef Iterator it);

        @ByVal
        @MemberGetter
        @Name({"operator*().first"})
        @StdString
        public final native String first();

        @ByRef
        @Name({"operator ++"})
        public final native Iterator increment();

        @ByVal
        @MemberGetter
        @Name({"operator*().second"})
        @StdString
        public final native String second();
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.QueryParams$iterator$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m26487d2 = {"LFj/k;", "Lkotlin/Pair;", "", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.QueryParams$iterator$1", m24904f = "QueryParams.kt", m24905l = {54}, m24906m = "invokeSuspend")
    public static final class C158291 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super Pair<? extends String, ? extends String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Iterator $end;
        final /* synthetic */ Iterator $it;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158291(Iterator iterator, Iterator iterator2, Continuation<? super C158291> continuation) {
            super(2, continuation);
            this.$it = iterator;
            this.$end = iterator2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158291 c158291 = new C158291(this.$it, this.$end, continuation);
            c158291.L$0 = obj;
            return c158291;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Object invoke(AbstractC1462k<? super Pair<? extends String, ? extends String>> abstractC1462k, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC1462k<? super Pair<String, String>>) abstractC1462k, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002b  */
        /* JADX WARN: Code duplicated, block: B:13:0x0046 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0044 -> B:14:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r5.L$0
                Fj.k r1 = (p128Fj.AbstractC1462k) r1
                ai.C8541r.m11034b(r6)
                goto L47
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                ai.C8541r.m11034b(r6)
                java.lang.Object r6 = r5.L$0
                Fj.k r6 = (p128Fj.AbstractC1462k) r6
                r1 = r6
            L21:
                com.apple.mediaservices.amskit.bindings.QueryParams$Iterator r6 = r5.$it
                com.apple.mediaservices.amskit.bindings.QueryParams$Iterator r3 = r5.$end
                boolean r6 = r6.equalTo(r3)
                if (r6 != 0) goto L4d
                kotlin.Pair r6 = new kotlin.Pair
                com.apple.mediaservices.amskit.bindings.QueryParams$Iterator r3 = r5.$it
                java.lang.String r3 = r3.first()
                com.apple.mediaservices.amskit.bindings.QueryParams$Iterator r4 = r5.$it
                java.lang.String r4 = r4.second()
                r6.<init>(r3, r4)
                r5.L$0 = r1
                r5.label = r2
                fi.a r6 = r1.mo2501a(r6, r5)
                if (r6 != r0) goto L47
                return r0
            L47:
                com.apple.mediaservices.amskit.bindings.QueryParams$Iterator r6 = r5.$it
                r6.increment()
                goto L21
            L4d:
                kotlin.Unit r5 = kotlin.Unit.f64582a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.bindings.QueryParams.C158291.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC1462k<? super Pair<String, String>> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C158291) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public QueryParams() {
        allocate();
    }

    private final native void allocate();

    @ByVal
    public final native Iterator begin();

    public final native boolean contains(@ByRef @Const @StdString String key);

    @Name({"emplace_back"})
    public final native void emplaceBack(@ByVal @StdString String key, @ByVal @StdString String value);

    @ByVal
    public final native Iterator end();

    @ByVal
    @OptionalStringAdapter
    public final native String getValue(@ByRef @Const @StdString String key);

    @Override // java.lang.Iterable
    public java.util.Iterator<Pair<? extends String, ? extends String>> iterator() {
        return C13019q.m16764l(new C158291(begin(), end(), null));
    }
}
