package com.apple.android.music.radio2;

import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import kotlin.jvm.internal.C19981l;
import p596d5.InterfaceC18051b;

/* JADX INFO: renamed from: com.apple.android.music.radio2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14263x implements InterfaceC10413c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14262w f49553a;

    public C14263x(C14262w c14262w) {
        this.f49553a = c14262w;
    }

    @Override // com.airbnb.epoxy.InterfaceC10413c0
    /* JADX INFO: renamed from: a */
    public final void mo14940a(C10438o result) {
        C19981l.m26525g(result, "result");
        C14262w c14262w = this.f49553a;
        RadioEpoxyController radioEpoxyController = c14262w.f49536h;
        if (radioEpoxyController != null) {
            radioEpoxyController.removeModelBuildListener(this);
        }
        result.m14962a(new a(c14262w));
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18051b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14262w f49554a;

        public a(C14262w c14262w) {
            this.f49554a = c14262w;
        }

        @Override // p596d5.InterfaceC18051b
        /* JADX INFO: renamed from: a */
        public final void mo8623a(int i10, int i11) {
            if (i10 == 0 && i11 == 1) {
                this.f49554a.scrollToTop();
            }
        }

        @Override // p596d5.InterfaceC18051b
        /* JADX INFO: renamed from: b */
        public final void mo8624b(int i10, int i11) {
        }

        @Override // p596d5.InterfaceC18051b
        /* JADX INFO: renamed from: e */
        public final void mo8626e(int i10, int i11) {
        }

        @Override // p596d5.InterfaceC18051b
        /* JADX INFO: renamed from: d */
        public final void mo8625d(int i10, int i11, Object obj) {
        }
    }
}
