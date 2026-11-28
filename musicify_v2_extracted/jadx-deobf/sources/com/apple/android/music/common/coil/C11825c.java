package com.apple.android.music.common.coil;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.coil.ImageDownloader", m24904f = "ImageDownloader.kt", m24905l = {43}, m24906m = "downloadImage")
public final class C11825c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C11824b f42558a;

    /* JADX INFO: renamed from: b */
    public Context f42559b;

    /* JADX INFO: renamed from: c */
    public EnumC11823a f42560c;

    /* JADX INFO: renamed from: d */
    public String f42561d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f42562e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C11824b f42563f;

    /* JADX INFO: renamed from: g */
    public int f42564g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11825c(C11824b c11824b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f42563f = c11824b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f42562e = obj;
        this.f42564g |= Integer.MIN_VALUE;
        return this.f42563f.m16012a(null, null, 0, 0, null, null, this);
    }
}
