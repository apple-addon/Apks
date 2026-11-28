package nk;

import java.security.cert.Certificate;
import java.util.List;
import jk.C5162a;
import jk.C5168g;
import jk.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends n implements p308oi.a<List<? extends Certificate>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5168g f66220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f66221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5162a f66222c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C5168g c5168g, s sVar, C5162a c5162a) {
        super(0);
        this.f66220a = c5168g;
        this.f66221b = sVar;
        this.f66222c = c5162a;
    }

    @Override // p308oi.a
    public final List<? extends Certificate> invoke() {
        vk.c cVar = this.f66220a.f61379b;
        kotlin.jvm.internal.l.d(cVar);
        return cVar.a(this.f66222c.f61331i.f61455d, this.f66221b.a());
    }
}
