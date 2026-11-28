package p020Ak;

import android.annotation.TargetApi;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p721jk.AbstractC19577F;

/* JADX INFO: renamed from: Ak.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class C0205w extends InterfaceC0190h.a {

    /* JADX INFO: renamed from: Ak.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class a<T> implements InterfaceC0190h<AbstractC19577F, Optional<T>> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0190h<AbstractC19577F, T> f685a;

        public a(InterfaceC0190h<AbstractC19577F, T> interfaceC0190h) {
            this.f685a = interfaceC0190h;
        }

        @Override // p020Ak.InterfaceC0190h
        public final Object convert(AbstractC19577F abstractC19577F) throws IOException {
            return Optional.ofNullable(this.f685a.convert(abstractC19577F));
        }
    }

    @Override // p020Ak.InterfaceC0190h.a
    /* JADX INFO: renamed from: b */
    public final InterfaceC0190h<AbstractC19577F, ?> mo373b(Type type, Annotation[] annotationArr, C0178G c0178g) {
        if (C0182K.m361e(type) != Optional.class) {
            return null;
        }
        return new a(c0178g.m353c(C0182K.m360d(0, (ParameterizedType) type), annotationArr));
    }
}
