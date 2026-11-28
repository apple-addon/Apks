package vc;

import ai.C8531h;
import ai.C8541r;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p151H0.C1852h;
import p292Nj.C4101g;
import p480X2.InterfaceC7615r;
import p496Xj.ExecutorC7857b;
import p520Z2.AbstractC8116f0;
import p520Z2.C8128j0;
import p520Z2.InterfaceC8132k1;

/* JADX INFO: renamed from: vc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23728g extends AbstractC8116f0 {

    /* JADX INFO: renamed from: c */
    public static final C23728g f79380c = new C23728g();

    /* JADX INFO: renamed from: d */
    public static final String f79381d = C23728g.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    public static final InterfaceC8132k1.a f79382e = InterfaceC8132k1.a.f28186a;

    public C23728g() {
        super(0);
    }

    @Override // p520Z2.AbstractC8116f0
    /* JADX INFO: renamed from: c */
    public final InterfaceC8132k1 mo10641c() {
        return f79382e;
    }

    @Override // p520Z2.AbstractC8116f0
    /* JADX INFO: renamed from: d */
    public final void mo10642d(Context context, InterfaceC7615r glanceId, int i10, Throwable throwable) throws Throwable {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(glanceId, "glanceId");
        C19981l.m26525g(throwable, "throwable");
        C20618O.f66915a.getClass();
        C20618O.m27180i(f79381d, throwable);
        super.mo10642d(context, glanceId, i10, throwable);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if (p520Z2.C8125i0.m10646a(r5, r0) == r8) goto L21;
     */
    @Override // p520Z2.AbstractC8116f0
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC18475a mo10643e(Context context, InterfaceC7615r interfaceC7615r, AbstractC18775c abstractC18775c) throws Throwable {
        C23725d c23725d;
        if (abstractC18775c instanceof C23725d) {
            c23725d = (C23725d) abstractC18775c;
            int i10 = c23725d.f79371d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23725d.f79371d = i10 - Integer.MIN_VALUE;
            } else {
                c23725d = new C23725d(this, abstractC18775c);
            }
        } else {
            c23725d = new C23725d(this, abstractC18775c);
        }
        Object objM6224f = c23725d.f79369b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23725d.f79371d;
        if (i11 != 0) {
            if (i11 == 1) {
                context = c23725d.f79368a;
                C8541r.m11034b(objM6224f);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6224f);
            }
            throw new C8531h();
        }
        C8541r.m11034b(objM6224f);
        new C8128j0(context);
        C8128j0.m10648b(interfaceC7615r);
        C20618O.f66915a.getClass();
        String tag = f79381d;
        C19981l.m26525g(tag, "tag");
        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
        C23727f c23727f = new C23727f(context, interfaceC7615r, null);
        c23725d.f79368a = context;
        c23725d.f79371d = 1;
        objM6224f = C4101g.m6224f(executorC7857b, c23727f, c23725d);
        if (objM6224f != enumC18475a) {
        }
        return enumC18475a;
        C1852h c1852h = new C1852h(1935936741, new C23726e(context, (MediaEntity) objM6224f), true);
        c23725d.f79368a = null;
        c23725d.f79371d = 2;
    }
}
