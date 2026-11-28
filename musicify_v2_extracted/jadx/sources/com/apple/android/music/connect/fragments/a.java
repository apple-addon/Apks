package com.apple.android.music.connect.fragments;

import H0.h;
import O1.q;
import Rb.n;
import com.apple.android.music.R;
import kotlin.Unit;
import p036bc.g;
import p308oi.p;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f42950a = new h(690184389, C0513a.f42951a, false);

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0513a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0513a f42951a = new C0513a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(q.s(interfaceC6988n2, R.string.report_concern_more_detail_hint), null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }
}
