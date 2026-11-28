package com.apple.android.music.player;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p507Y9.C7955f;
import p803oi.InterfaceC21237p;
import pa.C21546a;
import pa.C21550e;

/* JADX INFO: renamed from: com.apple.android.music.player.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$joinMediaRemoteSession$1", m24904f = "MediaSessionManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13874o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f48317a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f48318b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f48319c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f48320d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f48321e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C13834m0 f48322f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f48323g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13874o0(String str, String str2, String str3, String str4, String str5, C13834m0 c13834m0, String str6, Continuation<? super C13874o0> continuation) {
        super(2, continuation);
        this.f48317a = str;
        this.f48318b = str2;
        this.f48319c = str3;
        this.f48320d = str4;
        this.f48321e = str5;
        this.f48322f = c13834m0;
        this.f48323g = str6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13874o0(this.f48317a, this.f48318b, this.f48319c, this.f48320d, this.f48321e, this.f48322f, this.f48323g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13874o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C13834m0 c13834m0 = this.f48322f;
        C7955f c7955f = c13834m0.f48268i;
        if (c7955f != null) {
            c7955f.release();
        }
        c13834m0.f48268i = null;
        C7955f c7955f2 = new C7955f(c13834m0.f48260a);
        Iterator<C13834m0.c> it = c13834m0.f48272m.iterator();
        while (it.hasNext()) {
            it.next().mo17265g(c7955f2);
        }
        c13834m0.f48268i = c7955f2;
        String strM26779d = C4446c.m6770h().m26779d();
        String strM26778c = C4446c.m6770h().m26778c();
        String str = this.f48320d;
        String str2 = str == null ? "" : str;
        String str3 = this.f48319c;
        String str4 = str3 == null ? "" : str3;
        UUID uuidRandomUUID = UUID.randomUUID();
        C19981l.m26524f(uuidRandomUUID, "randomUUID(...)");
        String str5 = strM26779d == null ? "" : strM26779d;
        String str6 = this.f48321e;
        String str7 = str6 == null ? "" : str6;
        String str8 = this.f48323g;
        C21546a c21546a = new C21546a(this.f48317a, this.f48318b, str2, str4, uuidRandomUUID, str5, strM26778c, str7, str8 == null ? "" : str8);
        C7955f c7955f3 = c13834m0.f48268i;
        if (c7955f3 != null) {
            c21546a.toString();
            c7955f3.f27193j = false;
            C21550e c21550e = c7955f3.f27190f;
            if (c21550e != null) {
                c21546a.toString();
                c21550e.f69917e.m29457b(c21546a);
            }
        }
        return Unit.f64582a;
    }
}
