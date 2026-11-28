package com.apple.android.music.library3;

import Nj.C1709l;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44521b;

    public /* synthetic */ T0(Object obj, int i10) {
        this.f44520a = i10;
        this.f44521b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f44521b;
        switch (this.f44520a) {
            case 0:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
            default:
                p496yb.d response = (p496yb.d) obj;
                kotlin.jvm.internal.l.g(response, "response");
                Thread.dumpStack();
                C1709l c1709l = (C1709l) obj2;
                if (!c1709l.w()) {
                    c1709l.resumeWith(response);
                }
                return Unit.f62964a;
        }
    }
}
