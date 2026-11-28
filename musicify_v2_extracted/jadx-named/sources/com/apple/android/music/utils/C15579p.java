package com.apple.android.music.utils;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppUtil$zipAndSendFile$2", m24904f = "AppUtil.kt", m24905l = {1149, 1150}, m24906m = "invokeSuspend")
public final class C15579p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f52753c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15579p(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f52752b = str;
        this.f52753c = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15579p(this.f52753c, this.f52752b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15579p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (r6 == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52751a;
        Context context = this.f52753c;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C15564i c15564i = C15564i.f52666a;
        this.f52751a = 1;
        c15564i.getClass();
        File externalFilesDir = context.getExternalFilesDir(null);
        C19981l.m26522d(externalFilesDir);
        obj = C15564i.m19417F(this.f52752b, externalFilesDir.getAbsolutePath(), this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        C15564i c15564i2 = C15564i.f52666a;
        this.f52751a = 2;
        c15564i2.getClass();
        C7858c c7858c = C4087Y.f13770a;
        Object objM6224f = C4101g.m6224f(C6890q.f23247a, new C15569k(context, (String) obj, null), this);
        if (objM6224f != enumC18475a) {
            objM6224f = Unit.f64582a;
        }
    }
}
