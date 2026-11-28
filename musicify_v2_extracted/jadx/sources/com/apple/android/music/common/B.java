package com.apple.android.music.common;

import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f40329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Hh.i f40330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Hh.i f40331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40332d = B.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p452w6.c, Unit> f40334b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.l<? super p452w6.c, Unit> lVar) {
            this.f40334b = lVar;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            B b10 = B.this;
            String str = b10.f40332d;
            if (zBooleanValue) {
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                p308oi.l<p452w6.c, Unit> lVar = this.f40334b;
                if (mediaLibraryD0 == null) {
                    lVar.invoke(null);
                } else {
                    b10.f40329a = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p.i(Wh.a.f25062c).j(new C(b10, lVar), new Df.d(b10));
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {
        public b() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            String str = B.this.f40332d;
        }
    }

    public final void a() {
        Hh.i iVar = this.f40330b;
        if (iVar != null) {
            Eh.b.a(iVar);
        }
        Hh.i iVar2 = this.f40331c;
        if (iVar2 != null) {
            Eh.b.a(iVar2);
        }
        Hh.i iVar3 = this.f40329a;
        if (iVar3 != null) {
            Eh.b.a(iVar3);
        }
    }

    public final void b(p308oi.l<? super p452w6.c, Unit> lVar) {
        this.f40331c = com.apple.android.medialibrary.library.a.f37767F.i(p502yh.a.a()).j(new a(lVar), new b());
    }
}
