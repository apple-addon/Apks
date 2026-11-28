package com.apple.android.music.social.fragments;

import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f50092a = new H0.h(-352565155, C0605a.f50094a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f50093b = new H0.h(-1056428130, b.f50095a, false);

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0605a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0605a f50094a = new C0605a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p014ac.g.a(null, O1.q.s(interfaceC6988n2, R.string.social_profile_deleted_dialog_title), null, 0L, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50095a = new b();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p014ac.e.a(null, O1.q.s(interfaceC6988n2, R.string.social_profile_deleted_dialog_msg), null, 0L, 0, interfaceC6988n2, 0, 29);
            }
            return Unit.f62964a;
        }
    }
}
