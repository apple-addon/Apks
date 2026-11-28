package com.apple.android.music.radio3;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.radio3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$RadioRemoteDataSource$fetchRadioGroupResponse$1", m24904f = "RadioViewModel.kt", m24905l = {C13449BR.isShowOffYourPlaylistMode, 255, C13449BR.isTitleEditable}, m24906m = "invokeSuspend")
public final class C14300h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f49633a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f49634b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RadioViewModel.C14284b f49635c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14300h(RadioViewModel.C14284b c14284b, Continuation<? super C14300h> continuation) {
        super(2, continuation);
        this.f49635c = c14284b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C14300h c14300h = new C14300h(this.f49635c, continuation);
        c14300h.f49634b = obj;
        return c14300h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C14300h) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r1.emit((com.apple.android.music.mediaapi.repository.MediaApiResponse) r8, r7) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (r1.emit(null, r7) == r0) goto L25;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [Qj.h, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: int
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:59)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:32)
    	at jadx.core.dex.nodes.RootNode.resolveClass(RootNode.java:509)
    	at jadx.core.dex.nodes.utils.TypeUtils.getClassTypeVars(TypeUtils.java:53)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:175)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = this.f49633a;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    interfaceC4866h = (InterfaceC4866h) this.f49634b;
                    C8541r.m11034b(obj);
                } else if (r10 == 2) {
                    C8541r.m11034b(obj);
                } else {
                    if (r10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f49634b;
            MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
            builder.withGroup(MediaApiRepository.GroupType.EDITORIAL_GROUPING, "radio");
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
            HashMap mapM17711a = RadioViewModel.C14284b.m17711a(this.f49635c);
            this.f49634b = interfaceC4866h;
            this.f49633a = 1;
            obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM17711a, this);
            if (obj == enumC18475a) {
            }
            return enumC18475a;
            this.f49634b = interfaceC4866h;
            this.f49633a = 2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            this.f49634b = null;
            this.f49633a = 3;
        }
    }
}
