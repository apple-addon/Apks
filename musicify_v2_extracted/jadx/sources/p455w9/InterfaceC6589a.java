package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jk.B;
import kotlin.coroutines.Continuation;
import p150gi.c;

/* JADX INFO: renamed from: w9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6589a {
    Object A(String str, SocialBadgingViewModel.d dVar);

    Object B(Map map, boolean z10, c cVar);

    Object C(List list, c cVar);

    Object D(c cVar, String str, String str2, Map map);

    Object E(c cVar);

    Object F(Map<String, String> map, Continuation<? super MediaApiTopChartsResponse> continuation);

    Object G(String str, Map<String, String> map, Continuation<? super MediaApiResponse> continuation);

    Object H(String str, List list, Map map, c cVar);

    Object I(c cVar, String str, Map map);

    Object J(LinkedHashMap linkedHashMap, c cVar);

    Object K(String str, LinkedHashMap linkedHashMap, c cVar);

    Object L(c cVar, String str, Map map);

    Object M(String str, boolean z10, c cVar);

    Object N(String str, c cVar);

    Object O(List list, c cVar);

    Object P(c cVar, String str, Map map);

    Object Q(String str, HashMap map, c cVar);

    Object R(String str, String str2, LinkedHashMap linkedHashMap, c cVar);

    Object S(LinkedHashMap linkedHashMap, Continuation continuation);

    Object T(c cVar, String str, Map map);

    Object U(HashMap map, LinkedHashMap linkedHashMap, c cVar);

    Object V(Map map, c cVar);

    Object W(String str, c cVar);

    Object X(List list, c cVar);

    Object Y(LinkedHashMap linkedHashMap, Map map, c cVar);

    String Z();

    Object a(String str, String str2, LinkedHashMap linkedHashMap, c cVar);

    Object a0(List list, c cVar);

    Object b(LinkedHashMap linkedHashMap, c cVar);

    Object b0(c cVar, String str, String str2, Map map);

    Object c(String str, HashMap map, c cVar);

    Object c0(List list, c cVar);

    Object d(Map map, c cVar);

    Object d0(c cVar, String str, Map map);

    Object e(List list, Map map, c cVar);

    Object e0(c cVar, String str, Map map);

    Object f(String str, String str2, String str3, Map map, c cVar);

    Object f0(Continuation<? super String> continuation);

    Object g(String str, Continuation continuation);

    Object g0(Collection collection, c cVar);

    Object h(c cVar, String str, Map map);

    Object h0(List list, c cVar);

    Object i(Set set, String str, c cVar);

    Object i0(Map map, c cVar);

    Object j(Map map, c cVar);

    Object j0(c cVar);

    Object k(Map map, c cVar);

    Object k0(c cVar, String str, Map map);

    Object l(c cVar, String str, Map map);

    Object l0(HashMap map, c cVar);

    Object m(List list, c cVar);

    Object m0(Map map, c cVar);

    Object n(String str, String str2, String str3, String str4, String str5, String str6, Map map, c cVar);

    Object n0(Map<String, String> map, Continuation<? super MediaApiResponse> continuation);

    Object o(c cVar, String str, Map map);

    Object o0(c cVar, String str, Map map);

    Object p(LinkedHashMap linkedHashMap, B b10, c cVar);

    Object p0(String str, c cVar);

    Object q(c cVar, String str, String str2, Map map);

    Object r(byte[] bArr, c cVar);

    Object s(LinkedHashMap linkedHashMap, c cVar);

    Object t(c cVar, String str, String str2, Map map);

    Object u(String str, String str2, c cVar);

    Object v(c cVar);

    Object w(c cVar, String str, Map map);

    Object x(Map map, c cVar);

    Object y(String str, HashMap map, c cVar);

    Object z(LinkedHashMap linkedHashMap, c cVar);
}
