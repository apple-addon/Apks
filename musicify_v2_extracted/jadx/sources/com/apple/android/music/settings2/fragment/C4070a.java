package com.apple.android.music.settings2.fragment;

import Sa.d0;
import android.view.textclassifier.TextClassification;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4070a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49536a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49537b;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f49536a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                AccountSettingsSubscriptionFragmentKt.h((d0) this.f49537b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                interfaceC6988n.P(950061013);
                String strValueOf = String.valueOf(((TextClassification) this.f49537b).getLabel());
                interfaceC6988n.J();
                return strValueOf;
        }
    }
}
