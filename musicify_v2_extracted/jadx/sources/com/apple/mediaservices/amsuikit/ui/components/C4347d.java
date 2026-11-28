package com.apple.mediaservices.amsuikit.ui.components;

import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import java.util.List;
import kotlin.Unit;
import p456wa.J0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4347d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52273a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52276d;

    public /* synthetic */ C4347d(O0.i iVar, int i10, List list, int i11) {
        this.f52275c = iVar;
        this.f52274b = i10;
        this.f52276d = list;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f52273a) {
            case 0:
                int iIntValue = num.intValue();
                return AppleDialogKt.DialogActionButton$lambda$17((DialogAction) this.f52275c, (p308oi.a) this.f52276d, this.f52274b, interfaceC6988n, iIntValue);
            default:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(7);
                J0.a((O0.i) this.f52275c, this.f52274b, (List) this.f52276d, interfaceC6988n, iM);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C4347d(DialogAction dialogAction, p308oi.a aVar, int i10) {
        this.f52275c = dialogAction;
        this.f52276d = aVar;
        this.f52274b = i10;
    }
}
