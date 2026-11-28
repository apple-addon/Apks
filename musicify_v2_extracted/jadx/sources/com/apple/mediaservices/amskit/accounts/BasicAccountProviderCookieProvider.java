package com.apple.mediaservices.amskit.accounts;

import Gj.C1149a;
import Zj.a;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.bindings.Expected;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0097@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0097@¢\u0006\u0004\b\u001a\u0010\u0011J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00160\u0013H\u0097@¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "LZj/a;", "mutex", "Lai/z;", "Lcom/apple/mediaservices/amskit/accounts/DSID;", "accountDSID", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "storage", "<init>", "(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lkotlin/jvm/internal/g;)V", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "", "makeKey", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;", "", "removeExpiredCookies", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpCookie", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "addCookie", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", AccountProperties.Cookies, "addCookies", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "getCookies", "LZj/a;", "J", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class BasicAccountProviderCookieProvider implements ICookieProvider {
    private final long accountDSID;
    private final a mutex;
    private final IBasicAccountProviderStorage storage;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookie$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {BR.text, 337, 338}, m = "addCookie")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.addCookie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {BR.text, BR.querySummarizationLink, BR.querySummarizationTitle}, m = "addCookies")
    public static final class C42181 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42181(Continuation<? super C42181> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.addCookies(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$clear$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {BR.text, 356}, m = "clear")
    public static final class C42191 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C42191(Continuation<? super C42191> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.clear(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$getCookies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {BR.text, BR.rootPaddingTop, BR.rtlMirror}, m = "getCookies")
    public static final class C42201 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42201(Continuation<? super C42201> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.getCookies(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$removeExpiredCookies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", f = "BasicAccountProvider.kt", l = {BR.secondarySubTitle, BR.seekBarChangeListener}, m = "removeExpiredCookies")
    public static final class C42211 extends c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C42211(Continuation<? super C42211> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.removeExpiredCookies(this);
        }
    }

    public /* synthetic */ BasicAccountProviderCookieProvider(a aVar, long j10, IBasicAccountProviderStorage iBasicAccountProviderStorage, C5263g c5263g) {
        this(aVar, j10, iBasicAccountProviderStorage);
    }

    private final String makeKey(Cookie cookie) {
        return cookie.getDomain() + '|' + cookie.getName() + '|' + cookie.getPath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object removeExpiredCookies(Continuation<? super Unit> continuation) {
        C42211 c42211;
        long j10;
        Iterator it;
        Long expirationTimePoint;
        if (continuation instanceof C42211) {
            c42211 = (C42211) continuation;
            int i10 = c42211.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42211.label = i10 - Integer.MIN_VALUE;
            } else {
                c42211 = new C42211(continuation);
            }
        } else {
            c42211 = new C42211(continuation);
        }
        Object objMo200getCookieForAccount4PLdz1A = c42211.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42211.label;
        if (i11 == 0) {
            r.b(objMo200getCookieForAccount4PLdz1A);
            int i12 = Hj.a.f6551d;
            long jT = Hj.a.t(C1149a.v(new Date().getTime(), Hj.c.MILLISECONDS), Hj.c.SECONDS);
            IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
            long j11 = this.accountDSID;
            c42211.J$0 = jT;
            c42211.label = 1;
            objMo200getCookieForAccount4PLdz1A = iBasicAccountProviderStorage.mo200getCookieForAccount4PLdz1A(j11, c42211);
            if (objMo200getCookieForAccount4PLdz1A != aVar) {
                j10 = jT;
            }
            return aVar;
        }
        if (i11 == 1) {
            j10 = c42211.J$0;
            r.b(objMo200getCookieForAccount4PLdz1A);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c42211.J$0;
            it = (Iterator) c42211.L$0;
            r.b(objMo200getCookieForAccount4PLdz1A);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            expirationTimePoint = cookie.getExpirationTimePoint();
            if (expirationTimePoint == null && expirationTimePoint.longValue() <= j10) {
                IBasicAccountProviderStorage iBasicAccountProviderStorage2 = this.storage;
                long j12 = this.accountDSID;
                String strMakeKey = makeKey(cookie);
                c42211.L$0 = it;
                c42211.J$0 = j10;
                c42211.label = 2;
                if (iBasicAccountProviderStorage2.mo202removeCookieForAccountE0BElUM(j12, strMakeKey, c42211) == aVar) {
                    return aVar;
                }
            }
        }
        return Unit.f62964a;
        it = ((List) objMo200getCookieForAccount4PLdz1A).iterator();
        while (it.hasNext()) {
            Cookie cookie2 = (Cookie) it.next();
            expirationTimePoint = cookie2.getExpirationTimePoint();
            if (expirationTimePoint == null) {
            }
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider] */
    /* JADX WARN: Type inference failed for: r10v10, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.apple.mediaservices.amskit.accounts.Cookie, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.apple.mediaservices.amskit.accounts.Cookie] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object addCookie(Cookie cookie, Continuation<? super Expected<Unit>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th2;
        ?? r10;
        ?? r11;
        a aVar;
        ?? r12;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass2.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                a aVar3 = this.mutex;
                anonymousClass2.L$0 = cookie;
                anonymousClass2.L$1 = aVar3;
                anonymousClass2.label = 1;
                if (aVar3.a(anonymousClass2) != aVar2) {
                    r11 = cookie;
                    aVar = aVar3;
                }
                return aVar2;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    a aVar4 = (a) anonymousClass2.L$0;
                    r.b(obj);
                    cookie = aVar4;
                    anonymousClass2.L$0 = cookie;
                    anonymousClass2.label = 3;
                    if (removeExpiredCookies(anonymousClass2) != aVar2) {
                        r12 = cookie;
                        Expected expectedSuccess = Expected.INSTANCE.success(Unit.f62964a);
                        r12.b(null);
                        return expectedSuccess;
                    }
                    return aVar2;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r12 = (a) anonymousClass2.L$0;
                try {
                    r.b(obj);
                    r12 = r12;
                    Expected expectedSuccess2 = Expected.INSTANCE.success(Unit.f62964a);
                    r12.b(null);
                    return expectedSuccess2;
                } catch (Throwable th3) {
                    th2 = th3;
                    r10 = r12;
                    r10.b(null);
                    throw th2;
                }
            }
            a aVar5 = (a) anonymousClass2.L$1;
            Cookie cookie2 = (Cookie) anonymousClass2.L$0;
            r.b(obj);
            r11 = cookie2;
            aVar = aVar5;
            ?? r13 = this.storage;
            long j10 = this.accountDSID;
            String strMakeKey = makeKey(r11);
            anonymousClass2.L$0 = aVar;
            anonymousClass2.L$1 = null;
            anonymousClass2.label = 2;
            cookie = aVar;
            if (r13.mo199addCookieForAccountv3sQxsQ(j10, strMakeKey, r11, anonymousClass2) != aVar2) {
                anonymousClass2.L$0 = cookie;
                anonymousClass2.label = 3;
                if (removeExpiredCookies(anonymousClass2) != aVar2) {
                    r12 = cookie;
                    Expected expectedSuccess3 = Expected.INSTANCE.success(Unit.f62964a);
                    r12.b(null);
                    return expectedSuccess3;
                }
            }
            return aVar2;
        } catch (Throwable th4) {
            ?? r14 = cookie;
            th2 = th4;
            r10 = r14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:31:0x0076, B:33:0x007c, B:38:0x009c), top: B:53:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:53:0x0076->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r12.a(r6) == r0) goto L40;
     */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object addCookies(java.util.List<com.apple.mediaservices.amskit.accounts.Cookie> r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42181
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.C42181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r7 = 3
            r8 = 2
            r2 = 1
            r9 = 0
            if (r1 == 0) goto L60
            if (r1 == r2) goto L52
            if (r1 == r8) goto L41
            if (r1 != r7) goto L39
            java.lang.Object r10 = r6.L$0
            Zj.a r10 = (Zj.a) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L35
            goto Laa
        L35:
            r0 = move-exception
            r11 = r0
            goto Lb6
        L39:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L41:
            java.lang.Object r11 = r6.L$1
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r1 = r6.L$0
            Zj.a r1 = (Zj.a) r1
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L4e
            r12 = r1
            goto L76
        L4e:
            r0 = move-exception
            r10 = r0
            goto Lb8
        L52:
            java.lang.Object r11 = r6.L$1
            Zj.a r11 = (Zj.a) r11
            java.lang.Object r1 = r6.L$0
            java.util.List r1 = (java.util.List) r1
            p020ai.r.b(r12)
            r12 = r11
            r11 = r1
            goto L72
        L60:
            p020ai.r.b(r12)
            Zj.a r12 = r10.mutex
            r6.L$0 = r11
            r6.L$1 = r12
            r6.label = r2
            java.lang.Object r1 = r12.a(r6)
            if (r1 != r0) goto L72
            goto La8
        L72:
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> Lbb
        L76:
            boolean r1 = r11.hasNext()     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r11.next()     // Catch: java.lang.Throwable -> L98
            r5 = r1
            com.apple.mediaservices.amskit.accounts.Cookie r5 = (com.apple.mediaservices.amskit.accounts.Cookie) r5     // Catch: java.lang.Throwable -> L98
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r1 = r10.storage     // Catch: java.lang.Throwable -> L98
            long r2 = r10.accountDSID     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = r10.makeKey(r5)     // Catch: java.lang.Throwable -> L98
            r6.L$0 = r12     // Catch: java.lang.Throwable -> L98
            r6.L$1 = r11     // Catch: java.lang.Throwable -> L98
            r6.label = r8     // Catch: java.lang.Throwable -> L98
            java.lang.Object r1 = r1.mo199addCookieForAccountv3sQxsQ(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L98
            if (r1 != r0) goto L76
            goto La8
        L98:
            r0 = move-exception
            r10 = r0
            r1 = r12
            goto Lb8
        L9c:
            r6.L$0 = r12     // Catch: java.lang.Throwable -> L98
            r6.L$1 = r9     // Catch: java.lang.Throwable -> L98
            r6.label = r7     // Catch: java.lang.Throwable -> L98
            java.lang.Object r10 = r10.removeExpiredCookies(r6)     // Catch: java.lang.Throwable -> L98
            if (r10 != r0) goto La9
        La8:
            return r0
        La9:
            r10 = r12
        Laa:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = com.apple.mediaservices.amskit.bindings.Expected.INSTANCE     // Catch: java.lang.Throwable -> L35
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L35
            com.apple.mediaservices.amskit.bindings.Expected r11 = r11.success(r12)     // Catch: java.lang.Throwable -> L35
            r10.b(r9)
            return r11
        Lb6:
            r12 = r10
            goto Lbd
        Lb8:
            r11 = r10
            r12 = r1
            goto Lbd
        Lbb:
            r0 = move-exception
            r11 = r0
        Lbd:
            r12.b(r9)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider.addCookies(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object clear(Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C42191 c42191;
        a aVar;
        a aVar2;
        if (continuation instanceof C42191) {
            c42191 = (C42191) continuation;
            int i10 = c42191.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42191.label = i10 - Integer.MIN_VALUE;
            } else {
                c42191 = new C42191(continuation);
            }
        } else {
            c42191 = new C42191(continuation);
        }
        Object obj = c42191.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42191.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                aVar = this.mutex;
                c42191.L$0 = aVar;
                c42191.label = 1;
                if (aVar.a(c42191) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) c42191.L$0;
                try {
                    r.b(obj);
                    Expected expectedSuccess = Expected.INSTANCE.success(Unit.f62964a);
                    aVar2.b(null);
                    return expectedSuccess;
                } catch (Throwable th2) {
                    aVar = aVar2;
                    th = th2;
                    aVar.b(null);
                    throw th;
                }
            }
            a aVar4 = (a) c42191.L$0;
            r.b(obj);
            aVar = aVar4;
            IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
            long j10 = this.accountDSID;
            c42191.L$0 = aVar;
            c42191.label = 2;
            if (iBasicAccountProviderStorage.mo201removeAllCookieForAccount4PLdz1A(j10, c42191) != aVar3) {
                aVar2 = aVar;
                Expected expectedSuccess2 = Expected.INSTANCE.success(Unit.f62964a);
                aVar2.b(null);
                return expectedSuccess2;
            }
            return aVar3;
        } catch (Throwable th3) {
            th = th3;
            aVar.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider] */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object getCookies(Continuation<? super Expected<List<Cookie>>> continuation) throws Throwable {
        C42201 c42201;
        ?? r10;
        a aVar;
        Expected.Companion companion;
        Object objMo200getCookieForAccount4PLdz1A;
        Expected.Companion companion2;
        if (continuation instanceof C42201) {
            c42201 = (C42201) continuation;
            int i10 = c42201.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42201.label = i10 - Integer.MIN_VALUE;
            } else {
                c42201 = new C42201(continuation);
            }
        } else {
            c42201 = new C42201(continuation);
        }
        Object obj = c42201.result;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = c42201.label;
        try {
            if (r11 == 0) {
                r.b(obj);
                a aVar3 = this.mutex;
                c42201.L$0 = aVar3;
                c42201.label = 1;
                if (aVar3.a(c42201) != aVar2) {
                    aVar = aVar3;
                }
                return aVar2;
            }
            if (r11 != 1) {
                if (r11 != 2) {
                    if (r11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    companion2 = (Expected.Companion) c42201.L$1;
                    r10 = (a) c42201.L$0;
                    try {
                        r.b(obj);
                        r10 = r10;
                        Expected expectedSuccess = companion2.success(obj);
                        r10.b(null);
                        return expectedSuccess;
                    } catch (Throwable th2) {
                        th = th2;
                        r10.b(null);
                        throw th;
                    }
                }
                a aVar4 = (a) c42201.L$0;
                r.b(obj);
                r11 = aVar4;
                companion = Expected.INSTANCE;
                IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
                long j10 = this.accountDSID;
                c42201.L$0 = r11;
                c42201.L$1 = companion;
                c42201.label = 3;
                objMo200getCookieForAccount4PLdz1A = iBasicAccountProviderStorage.mo200getCookieForAccount4PLdz1A(j10, c42201);
                if (objMo200getCookieForAccount4PLdz1A != aVar2) {
                    obj = objMo200getCookieForAccount4PLdz1A;
                    companion2 = companion;
                    r10 = r11;
                    Expected expectedSuccess2 = companion2.success(obj);
                    r10.b(null);
                    return expectedSuccess2;
                }
                return aVar2;
            }
            a aVar5 = (a) c42201.L$0;
            r.b(obj);
            aVar = aVar5;
            c42201.L$0 = aVar;
            c42201.label = 2;
            r11 = aVar;
            if (removeExpiredCookies(c42201) != aVar2) {
                companion = Expected.INSTANCE;
                IBasicAccountProviderStorage iBasicAccountProviderStorage2 = this.storage;
                long j11 = this.accountDSID;
                c42201.L$0 = r11;
                c42201.L$1 = companion;
                c42201.label = 3;
                objMo200getCookieForAccount4PLdz1A = iBasicAccountProviderStorage2.mo200getCookieForAccount4PLdz1A(j11, c42201);
                if (objMo200getCookieForAccount4PLdz1A != aVar2) {
                    obj = objMo200getCookieForAccount4PLdz1A;
                    companion2 = companion;
                    r10 = r11;
                    Expected expectedSuccess3 = companion2.success(obj);
                    r10.b(null);
                    return expectedSuccess3;
                }
            }
            return aVar2;
        } catch (Throwable th3) {
            th = th3;
            r10 = r11;
        }
    }

    private BasicAccountProviderCookieProvider(a mutex, long j10, IBasicAccountProviderStorage storage) {
        l.g(mutex, "mutex");
        l.g(storage, "storage");
        this.mutex = mutex;
        this.accountDSID = j10;
        this.storage = storage;
    }
}
