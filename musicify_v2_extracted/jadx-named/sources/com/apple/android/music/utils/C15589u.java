package com.apple.android.music.utils;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.utils.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AuditLibraryTool", m24904f = "AuditLibraryTool.kt", m24905l = {C13449BR.isSelected}, m24906m = "queryDownloadedItems")
public final class C15589u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f52820a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15585s f52821b;

    /* JADX INFO: renamed from: c */
    public int f52822c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15589u(C15585s c15585s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f52821b = c15585s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f52820a = obj;
        this.f52822c |= Integer.MIN_VALUE;
        return C15585s.m19470a(this.f52821b, this);
    }
}
