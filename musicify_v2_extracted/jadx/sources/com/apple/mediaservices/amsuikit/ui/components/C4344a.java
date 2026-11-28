package com.apple.mediaservices.amsuikit.ui.components;

import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import kotlin.Unit;
import p242la.C5325c;
import p242la.C5365p0;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4344a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52265d;

    public /* synthetic */ C4344a(int i10, int i11, Object obj, Object obj2) {
        this.f52262a = i11;
        this.f52264c = obj;
        this.f52265d = obj2;
        this.f52263b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f52262a) {
            case 0:
                int iIntValue = num.intValue();
                return AppleDialogKt.DialogActionButton$lambda$14((DialogAction) this.f52264c, (p308oi.a) this.f52265d, this.f52263b, interfaceC6988n, iIntValue);
            default:
                num.intValue();
                C5365p0.b((C5525w) this.f52264c, (C5325c) this.f52265d, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f52263b | 1));
                return Unit.f62964a;
        }
    }
}
