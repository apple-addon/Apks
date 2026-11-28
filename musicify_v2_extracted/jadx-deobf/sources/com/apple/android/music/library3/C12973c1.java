package com.apple.android.music.library3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p658gc.C18715d;
import p689i7.C19116a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryMainTabKt$offlineArtworkUrl$2", m24904f = "LibraryMainTab.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12973c1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f45808a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f45809b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f45810c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12973c1(MediaEntity mediaEntity, Context context, String str, Continuation<? super C12973c1> continuation) {
        super(2, continuation);
        this.f45808a = mediaEntity;
        this.f45809b = context;
        this.f45810c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12973c1(this.f45808a, this.f45809b, this.f45810c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C12973c1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Long persistentId = this.f45808a.getPersistentId();
        long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
        C18715d.m24829d().getClass();
        if (C18715d.m24831f(this.f45809b) || jLongValue == 0 || C19116a.m25333k(this.f45810c) || !C19116a.m25331i(jLongValue)) {
            return null;
        }
        return C19116a.m25328f(jLongValue);
    }
}
