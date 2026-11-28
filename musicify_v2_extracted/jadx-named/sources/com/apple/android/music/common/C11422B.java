package com.apple.android.music.common;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.Unit;
import p081Df.C0853d;
import p083Dh.InterfaceC0873e;
import p105Eh.EnumC1101b;
import p167Hh.C1976i;
import p475Wh.C7482a;
import p803oi.InterfaceC21233l;
import p926w6.C24320c;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11422B {

    /* JADX INFO: renamed from: a */
    public C1976i f41512a;

    /* JADX INFO: renamed from: b */
    public C1976i f41513b;

    /* JADX INFO: renamed from: c */
    public C1976i f41514c;

    /* JADX INFO: renamed from: d */
    public final String f41515d = C11422B.class.getSimpleName();

    /* JADX INFO: renamed from: com.apple.android.music.common.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<C24320c, Unit> f41517b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super C24320c, Unit> interfaceC21233l) {
            this.f41517b = interfaceC21233l;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C11422B c11422b = C11422B.this;
            String str = c11422b.f41515d;
            if (zBooleanValue) {
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                InterfaceC21233l<C24320c, Unit> interfaceC21233l = this.f41517b;
                if (mediaLibraryM15114d0 == null) {
                    interfaceC21233l.invoke(null);
                } else {
                    c11422b.f41512a = ((C10503a) mediaLibraryM15114d0).f38380p.m32278i(C7482a.f25399c).m32279j(new C11490C(c11422b, interfaceC21233l), new C0853d(c11422b));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC0873e {
        public b() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            String str = C11422B.this.f41515d;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15740a() {
        C1976i c1976i = this.f41513b;
        if (c1976i != null) {
            EnumC1101b.m1809a(c1976i);
        }
        C1976i c1976i2 = this.f41514c;
        if (c1976i2 != null) {
            EnumC1101b.m1809a(c1976i2);
        }
        C1976i c1976i3 = this.f41512a;
        if (c1976i3 != null) {
            EnumC1101b.m1809a(c1976i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m15741b(InterfaceC21233l<? super C24320c, Unit> interfaceC21233l) {
        this.f41514c = C10503a.f38360F.m32278i(C25431a.m31570a()).m32279j(new a(interfaceC21233l), new b());
    }
}
