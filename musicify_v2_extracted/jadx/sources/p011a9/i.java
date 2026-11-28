package p011a9;

import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a<Unit> f28886c;

    public i(String title, boolean z10, a<Unit> onClick) {
        l.g(title, "title");
        l.g(onClick, "onClick");
        this.f28884a = title;
        this.f28885b = z10;
        this.f28886c = onClick;
    }
}
