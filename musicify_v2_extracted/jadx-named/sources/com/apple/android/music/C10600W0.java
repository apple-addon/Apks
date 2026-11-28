package com.apple.android.music;

import ai.C8541r;
import bi.C10056H;
import bi.C10077p;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.InterfaceC10493b;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.queue.LookupHelper;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10600W0 implements InterfaceC10493b {

    /* JADX INFO: renamed from: a */
    public final String f39394a = C10600W0.class.getSimpleName();

    /* JADX INFO: renamed from: com.apple.android.music.W0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.SSLookupRequestProvider$executeLookupRequest$1", m24904f = "SSLookupRequestProvider.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39396b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f39397c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f39398d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39399e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, boolean z10, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39396b = str;
            this.f39397c = str2;
            this.f39398d = z10;
            this.f39399e = str3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C10600W0.this.new a(this.f39396b, this.f39397c, this.f39398d, this.f39399e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super NetworkResponseKotlin.NetworkResponseKotlinNative> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Response response;
            C10600W0 c10600w0 = C10600W0.this;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            try {
                String str = c10600w0.f39394a;
                List listM2870a0 = C1708A.m2870a0(this.f39396b, new String[]{","}, 6);
                ArrayList arrayList = new ArrayList(C10077p.m14397A(listM2870a0, 10));
                Iterator it = listM2870a0.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1708A.m2880k0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                if (strArr.length != 0) {
                    response = LookupHelper.lookupMLCoreBlocking(strArr, this.f39397c, this.f39398d, this.f39399e);
                    Objects.toString(response);
                    return new NetworkResponseKotlin.NetworkResponseKotlinNative(response.getStatusCode(), Data.DataPtr.create(response.getBody(), response.getBody().length, true), C10056H.m14330y(response.getHeaders()));
                }
                throw new IllegalArgumentException("itemIds is empty! itemIds: " + strArr);
            } catch (Exception unused) {
                String str2 = c10600w0.f39394a;
                response = new Response();
                response.setStatusCode(-1);
            }
        }
    }

    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.InterfaceC10493b
    /* JADX INFO: renamed from: a */
    public final NetworkResponseKotlin.NetworkResponseKotlinNative mo15058a(String caller, String itemIdentifiers, String keyProfile, boolean z10) {
        C19981l.m26525g(caller, "caller");
        C19981l.m26525g(itemIdentifiers, "itemIdentifiers");
        C19981l.m26525g(keyProfile, "keyProfile");
        return (NetworkResponseKotlin.NetworkResponseKotlinNative) C4101g.m6222d(C18311f.f58862a, new a(itemIdentifiers, keyProfile, z10, caller, null));
    }
}
