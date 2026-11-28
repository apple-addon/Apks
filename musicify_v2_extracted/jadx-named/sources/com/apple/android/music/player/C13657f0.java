package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p098Ea.C1043b;
import p196J4.AbstractServiceC2541A1;
import p196J4.C2788u;
import p292Nj.InterfaceC4052G;
import p434Uf.AbstractC6765E;
import p803oi.InterfaceC21237p;
import p902ui.C23535f;
import p902ui.C23539j;
import p987z3.C25744w;

/* JADX INFO: renamed from: com.apple.android.music.player.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$onGetSearchResult$1", m24904f = "MediaSessionCallbacks.kt", m24905l = {189}, m24906m = "invokeSuspend")
public final class C13657f0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C2788u<AbstractC6765E<C25744w>>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47692a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f47693b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractServiceC2541A1.a f47694c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractServiceC2541A1.b f47695d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f47696e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13657f0(String str, AbstractServiceC2541A1.a aVar, AbstractServiceC2541A1.b bVar, int i10, Continuation<? super C13657f0> continuation) {
        super(2, continuation);
        this.f47693b = str;
        this.f47694c = aVar;
        this.f47695d = bVar;
        this.f47696e = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13657f0(this.f47693b, this.f47694c, this.f47695d, this.f47696e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C2788u<AbstractC6765E<C25744w>>> continuation) {
        return ((C13657f0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ?? arrayList;
        MediaEntity[] data;
        MediaEntity[] data2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47692a;
        AbstractServiceC2541A1.a aVar = this.f47694c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            String strM1780a = null;
            Bundle bundle = aVar != null ? aVar.f8076a : null;
            this.f47692a = 1;
            C1043b c1043b = C1043b.f3301a;
            c1043b.getClass();
            if (bundle != null) {
                C1043b.m1775l(bundle);
                C1043b.c.a aVar2 = C1043b.c.Companion;
                String strM1773j = C1043b.m1773j(bundle);
                if (strM1773j == null) {
                    strM1773j = "";
                }
                aVar2.getClass();
                strM1780a = C1043b.c.a.m1780a(strM1773j);
            }
            obj = c1043b.m1776m(C1043b.m1770g(this.f47693b, strM1780a, bundle), strM1780a, true, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        int length = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? 0 : data2.length;
        String str = this.f47695d.f9044a.f8176i;
        int i11 = this.f47696e;
        if (length > i11) {
            length = i11;
        }
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            arrayList = C10085x.f36819a;
        } else {
            C23535f indices = C23539j.m29866n(0, length);
            C19981l.m26525g(indices, "indices");
            MediaEntity[] mediaEntityArr = (MediaEntity[]) (indices.isEmpty() ? C20236f0.m26732n(data, 0, 0) : C20236f0.m26732n(data, indices.f78732a, indices.f78733b + 1));
            arrayList = new ArrayList(mediaEntityArr.length);
            for (MediaEntity mediaEntity : mediaEntityArr) {
                C13616P.f47357a.getClass();
                arrayList.add(C13616P.m17261d(mediaEntity));
            }
        }
        return C2788u.m4648d(C10083v.m14426M0((Iterable) arrayList), aVar);
    }
}
