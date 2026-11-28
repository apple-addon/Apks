package com.apple.android.music.player;

import J4.A1;
import J4.C1468u;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p242la.C5335f0;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.player.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onGetSearchResult$1", f = "MediaSessionCallbacks.kt", l = {189}, m = "invokeSuspend")
public final class C3893f0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C1468u<Uf.E<C7059w>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A1.a f46423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A1.b f46424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f46425e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3893f0(String str, A1.a aVar, A1.b bVar, int i10, Continuation<? super C3893f0> continuation) {
        super(2, continuation);
        this.f46422b = str;
        this.f46423c = aVar;
        this.f46424d = bVar;
        this.f46425e = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3893f0(this.f46422b, this.f46423c, this.f46424d, this.f46425e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super C1468u<Uf.E<C7059w>>> continuation) {
        return ((C3893f0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ?? arrayList;
        MediaEntity[] data;
        MediaEntity[] data2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46421a;
        A1.a aVar2 = this.f46423c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            String strA = null;
            Bundle bundle = aVar2 != null ? aVar2.f7985a : null;
            this.f46421a = 1;
            Ea.b bVar = Ea.b.f3295a;
            bVar.getClass();
            if (bundle != null) {
                Ea.b.l(bundle);
                Ea.b.c.a aVar3 = Ea.b.c.Companion;
                String strJ = Ea.b.j(bundle);
                if (strJ == null) {
                    strJ = "";
                }
                aVar3.getClass();
                strA = Ea.b.c.a.a(strJ);
            }
            obj = bVar.m(Ea.b.g(this.f46422b, strA, bundle), strA, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        int length = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? 0 : data2.length;
        String str = this.f46424d.f8937a.f8085i;
        int i11 = this.f46425e;
        if (length > i11) {
            length = i11;
        }
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            arrayList = p042bi.x.f36258a;
        } else {
            p425ui.f indices = p425ui.j.n(0, length);
            kotlin.jvm.internal.l.g(indices, "indices");
            MediaEntity[] mediaEntityArr = (MediaEntity[]) (indices.isEmpty() ? C5335f0.n(data, 0, 0) : C5335f0.n(data, indices.f76976a, indices.f76977b + 1));
            arrayList = new ArrayList(mediaEntityArr.length);
            for (MediaEntity mediaEntity : mediaEntityArr) {
                P.f46089a.getClass();
                arrayList.add(P.d(mediaEntity));
            }
        }
        return C1468u.d(p042bi.v.M0((Iterable) arrayList), aVar2);
    }
}
