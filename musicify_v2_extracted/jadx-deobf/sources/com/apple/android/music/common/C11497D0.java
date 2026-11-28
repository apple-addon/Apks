package com.apple.android.music.common;

import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: com.apple.android.music.common.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11497D0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC0873e<Throwable> f41620a;

    /* JADX INFO: renamed from: com.apple.android.music.common.D0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC0873e<Throwable> {

        /* JADX INFO: renamed from: a */
        public C11497D0 f41621a;

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Throwable th2) throws Throwable {
            Throwable th3 = th2;
            InterfaceC0873e<Throwable> interfaceC0873e = this.f41621a.f41620a;
            if (interfaceC0873e != null) {
                try {
                    interfaceC0873e.accept(th3);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m15767a() {
        a aVar = new a();
        aVar.f41621a = this;
        return aVar;
    }
}
