package p116F7;

import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F7.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$onAddToLibrarySuccess$2", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {666}, m24906m = "invokeSuspend")
public final class C1308B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C1341x f3968a;

    /* JADX INFO: renamed from: b */
    public AddToLibrarySuccessMLEvent f3969b;

    /* JADX INFO: renamed from: c */
    public Iterator f3970c;

    /* JADX INFO: renamed from: d */
    public int f3971d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Set<Integer> f3972e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1341x f3973f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f3974g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AddToLibrarySuccessMLEvent f3975h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308B(Set<Integer> set, C1341x c1341x, String str, AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent, Continuation<? super C1308B> continuation) {
        super(2, continuation);
        this.f3972e = set;
        this.f3973f = c1341x;
        this.f3974g = str;
        this.f3975h = addToLibrarySuccessMLEvent;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1308B(this.f3972e, this.f3973f, this.f3974g, this.f3975h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1308B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:33:0x002d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r12.f3971d
            F7.x r2 = r12.f3973f
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            java.util.Iterator r1 = r12.f3970c
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r4 = r12.f3969b
            F7.x r5 = r12.f3968a
            ai.C8541r.m11034b(r13)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            goto L2d
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1d:
            ai.C8541r.m11034b(r13)
            java.util.Set<java.lang.Integer> r13 = r12.f3972e
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1 = r12.f3975h
            r4 = r1
            r5 = r2
            r1 = r13
        L2d:
            boolean r13 = r1.hasNext()
            if (r13 == 0) goto L8e
            java.lang.Object r13 = r1.next()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r6 = r5.f4040b
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getItemAtPos(r13)
            if (r6 == 0) goto L2d
            E7.s r7 = p095E7.C1022s.f3256a
            long r8 = r4.f3294b
            r7.getClass()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 != 0) goto L69
            boolean r7 = r6.isAvailable()
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r10 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r11 = r6.getPersistentId()
            if (r11 == 0) goto L62
            long r8 = r11.longValue()
        L62:
            r10.<init>(r8)
            r10.setAvailable(r7)
            r7 = r10
        L69:
            r7.setInMyLibrary(r3)
            boolean r8 = r7.getIsDownloaded()
            if (r8 == 0) goto L74
            r8 = 3
            goto L75
        L74:
            r8 = r3
        L75:
            r7.setActionButtonState(r8)
            r6.setLibraryAttributes(r7)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r7 = r5.f4040b     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3968a = r5     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3969b = r4     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3970c = r1     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3971d = r3     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            java.lang.Object r13 = r7.onTrackAddedToLibrary(r6, r13, r12)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            if (r13 != r0) goto L2d
            return r0
        L8c:
            r12 = move-exception
            throw r12
        L8e:
            E7.r r13 = r2.f4042d
            r13.m1736a()
            java.lang.String r12 = r12.f3974g
            r2.m2257d(r12)
            kotlin.Unit r12 = kotlin.Unit.f64582a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p116F7.C1308B.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
