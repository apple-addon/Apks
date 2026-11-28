package p242la;

import G5.f;
import O0.i;
import Rb.A;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p268mh.C5525w;
import p308oi.l;
import p308oi.p;
import p456wa.C6703v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63464a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f63467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f63468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f63469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f63470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f63471h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f63472j;

    public /* synthetic */ A1(MediaEntity mediaEntity, i iVar, C5525w c5525w, String str, A a10, R4.i iVar2, f fVar, int i10) {
        this.f63467d = mediaEntity;
        this.f63468e = iVar;
        this.f63469f = c5525w;
        this.f63465b = str;
        this.f63470g = a10;
        this.f63471h = iVar2;
        this.f63472j = fVar;
        this.f63466c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f63464a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(this.f63466c | 1);
                MediaEntity mediaEntity = (MediaEntity) this.f63467d;
                C5525w c5525w = (C5525w) this.f63469f;
                A a10 = (A) this.f63470g;
                R4.i iVar = (R4.i) this.f63471h;
                f fVar = (f) this.f63472j;
                B1.c(mediaEntity, (i) this.f63468e, c5525w, this.f63465b, a10, iVar, fVar, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = o.m(1);
                List list = (List) this.f63469f;
                List list2 = (List) this.f63470g;
                l lVar = this.f63471h;
                l lVar2 = (l) this.f63472j;
                C6703v.d(this.f63465b, (List) this.f63467d, (List) this.f63468e, this.f63466c, list, list2, lVar, lVar2, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ A1(String str, List list, List list2, int i10, List list3, List list4, l lVar, l lVar2, int i11) {
        this.f63465b = str;
        this.f63467d = list;
        this.f63468e = list2;
        this.f63466c = i10;
        this.f63469f = list3;
        this.f63470g = list4;
        this.f63471h = lVar;
        this.f63472j = lVar2;
    }
}
