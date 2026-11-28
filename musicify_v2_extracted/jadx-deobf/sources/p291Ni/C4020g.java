package p291Ni;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1168v;
import p738kj.C19955d;

/* JADX INFO: renamed from: Ni.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4020g extends C4012K {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f13687l = 0;

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1168v m6105a(InterfaceC1168v functionDescriptor) {
        C19981l.m26525g(functionDescriptor, "functionDescriptor");
        C18167f name = functionDescriptor.getName();
        C19981l.m26524f(name, "getName(...)");
        if (m6106b(name)) {
            return (InterfaceC1168v) C19955d.m26448b(functionDescriptor, C4018e.f13685a);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6106b(C18167f c18167f) {
        C19981l.m26525g(c18167f, "<this>");
        return C4012K.f13669e.contains(c18167f);
    }
}
