package com.apple.android.music;

import Nj.C1699g;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.queue.LookupHelper;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38236a = W0.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSLookupRequestProvider$executeLookupRequest$1", f = "SSLookupRequestProvider.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f38239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f38240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f38241e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, boolean z10, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38238b = str;
            this.f38239c = str2;
            this.f38240d = z10;
            this.f38241e = str3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return W0.this.new a(this.f38238b, this.f38239c, this.f38240d, this.f38241e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Response response;
            W0 w10 = W0.this;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            try {
                String str = w10.f38236a;
                List listA0 = Gj.A.a0(this.f38238b, new String[]{","}, 6);
                ArrayList arrayList = new ArrayList(p042bi.p.A(listA0, 10));
                Iterator it = listA0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Gj.A.k0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                if (strArr.length != 0) {
                    response = LookupHelper.lookupMLCoreBlocking(strArr, this.f38239c, this.f38240d, this.f38241e);
                    Objects.toString(response);
                    return new NetworkResponseKotlin.NetworkResponseKotlinNative(response.getStatusCode(), Data.DataPtr.create(response.getBody(), response.getBody().length, true), p042bi.H.y(response.getHeaders()));
                }
                throw new IllegalArgumentException("itemIds is empty! itemIds: " + strArr);
            } catch (Exception unused) {
                String str2 = w10.f38236a;
                response = new Response();
                response.setStatusCode(-1);
            }
        }
    }

    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b
    public final NetworkResponseKotlin.NetworkResponseKotlinNative a(String caller, String itemIdentifiers, String keyProfile, boolean z10) {
        kotlin.jvm.internal.l.g(caller, "caller");
        kotlin.jvm.internal.l.g(itemIdentifiers, "itemIdentifiers");
        kotlin.jvm.internal.l.g(keyProfile, "keyProfile");
        return (NetworkResponseKotlin.NetworkResponseKotlinNative) C1699g.d(p108ei.f.f57341a, new a(itemIdentifiers, keyProfile, z10, caller, null));
    }
}
