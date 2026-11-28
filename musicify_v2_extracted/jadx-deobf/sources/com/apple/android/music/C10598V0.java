package com.apple.android.music;

import ai.C8541r;
import com.apple.android.music.storeapi.model.Bag;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import lb.C20309d;
import p067D1.C0767v;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p326Pb.C4603e;
import p625ei.C18311f;
import p713jb.C19485j;
import p803oi.InterfaceC21237p;
import p990z6.InterfaceC25753d;

/* JADX INFO: renamed from: com.apple.android.music.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10598V0 implements InterfaceC25753d {

    /* JADX INFO: renamed from: com.apple.android.music.V0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.SSBagProvider$getBagValue$1", m24904f = "SSBagProvider.kt", m24905l = {12}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39387a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39388b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39388b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39388b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String strUrlFromKey;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39387a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C20307b c20307bM1394e = C0767v.m1394e();
                this.f39387a = 1;
                obj = C4603e.m6901b(new C20309d(c20307bM1394e, C20307b.a.None, C19485j.a.f62646V2, null), this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Bag bag = (Bag) obj;
            return (bag == null || (strUrlFromKey = bag.urlFromKey(this.f39388b)) == null) ? "" : strUrlFromKey;
        }
    }

    @Override // p990z6.InterfaceC25753d
    /* JADX INFO: renamed from: a */
    public final String mo15217a(String key) {
        C19981l.m26525g(key, "key");
        return (String) C4101g.m6222d(C18311f.f58862a, new a(key, null));
    }
}
