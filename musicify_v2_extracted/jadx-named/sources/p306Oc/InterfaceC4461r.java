package p306Oc;

import com.bumptech.glide.load.data.InterfaceC16285d;
import java.util.Collections;
import java.util.List;
import p183Ic.C2364i;
import p183Ic.InterfaceC2361f;
import p315P0.C4569o;

/* JADX INFO: renamed from: Oc.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4461r<Model, Data> {

    /* JADX INFO: renamed from: Oc.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2361f f15162a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC2361f> f15163b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC16285d<Data> f15164c;

        public a(InterfaceC2361f interfaceC2361f, InterfaceC16285d<Data> interfaceC16285d) {
            this(interfaceC2361f, Collections.EMPTY_LIST, interfaceC16285d);
        }

        public a(InterfaceC2361f interfaceC2361f, List<InterfaceC2361f> list, InterfaceC16285d<Data> interfaceC16285d) {
            C4569o.m6867h(interfaceC2361f, "Argument must not be null");
            this.f15162a = interfaceC2361f;
            C4569o.m6867h(list, "Argument must not be null");
            this.f15163b = list;
            C4569o.m6867h(interfaceC16285d, "Argument must not be null");
            this.f15164c = interfaceC16285d;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo6759a(Model model);

    /* JADX INFO: renamed from: b */
    a<Data> mo6760b(Model model, int i10, int i11, C2364i c2364i);
}
