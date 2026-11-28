package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p118F9.C1357c;
import p195J3.C2533x;
import p432Ud.C6755c;
import p432Ud.InterfaceC6753a;
import p432Ud.InterfaceC6754b;

/* JADX INFO: renamed from: com.google.android.flexbox.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16477a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6753a f54117a;

    /* JADX INFO: renamed from: b */
    public boolean[] f54118b;

    /* JADX INFO: renamed from: c */
    public int[] f54119c;

    /* JADX INFO: renamed from: d */
    public long[] f54120d;

    /* JADX INFO: renamed from: e */
    public long[] f54121e;

    /* JADX INFO: renamed from: com.google.android.flexbox.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public List<C6755c> f54122a;

        /* JADX INFO: renamed from: b */
        public int f54123b;
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a */
        public int f54124a;

        /* JADX INFO: renamed from: b */
        public int f54125b;

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            int i10 = this.f54125b;
            int i11 = bVar2.f54125b;
            return i10 != i11 ? i10 - i11 : this.f54124a - bVar2.f54124a;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Order{order=");
            sb2.append(this.f54125b);
            sb2.append(", index=");
            return C2533x.m4043d(sb2, this.f54124a, '}');
        }
    }

    public C16477a(InterfaceC6753a interfaceC6753a) {
        this.f54117a = interfaceC6753a;
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m20305e(int i10, int i11, List list) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        C6755c c6755c = new C6755c();
        c6755c.f22923g = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(c6755c);
            }
            arrayList.add((C6755c) list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(c6755c);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static int[] m20306r(int i10, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i12 = bVar.f54124a;
            iArr[i11] = i12;
            sparseIntArray.append(i12, bVar.f54125b);
            i11++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m20307a(List<C6755c> list, C6755c c6755c, int i10, int i11) {
        c6755c.f22929m = i11;
        this.f54117a.mo9064i(c6755c);
        c6755c.f22932p = i10;
        list.add(c6755c);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    /* JADX INFO: renamed from: b */
    public final void m20308b(a aVar, int i10, int i11, int i12, int i13, int i14, List<C6755c> list) {
        int iMo9061e;
        InterfaceC6754b interfaceC6754b;
        int i15;
        boolean z10;
        int i16 = i10;
        InterfaceC6753a interfaceC6753a = this.f54117a;
        boolean zMo9067l = interfaceC6753a.mo9067l();
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        List<C6755c> arrayList = list == null ? new ArrayList<>() : list;
        aVar.f54122a = arrayList;
        boolean z11 = i14 == -1;
        int paddingStart = zMo9067l ? interfaceC6753a.getPaddingStart() : interfaceC6753a.getPaddingTop();
        int paddingEnd = zMo9067l ? interfaceC6753a.getPaddingEnd() : interfaceC6753a.getPaddingBottom();
        int paddingTop = zMo9067l ? interfaceC6753a.getPaddingTop() : interfaceC6753a.getPaddingStart();
        int paddingBottom = zMo9067l ? interfaceC6753a.getPaddingBottom() : interfaceC6753a.getPaddingEnd();
        C6755c c6755c = new C6755c();
        int i17 = i13;
        int i18 = 1;
        c6755c.f22931o = i17;
        int i19 = paddingStart + paddingEnd;
        c6755c.f22921e = i19;
        int flexItemCount = interfaceC6753a.getFlexItemCount();
        boolean z12 = z11;
        int i20 = Integer.MIN_VALUE;
        int iCombineMeasuredStates = 0;
        int i21 = 0;
        int i22 = 0;
        while (i17 < flexItemCount) {
            int i23 = flexItemCount;
            View viewMo9065j = interfaceC6753a.mo9065j(i17);
            if (viewMo9065j != null) {
                if (viewMo9065j.getVisibility() == 8) {
                    c6755c.f22925i++;
                    c6755c.f22924h++;
                    if (i17 == i23 - 1 && c6755c.m9085a() != 0) {
                        m20307a(arrayList, c6755c, i17, i21);
                    }
                } else {
                    if (viewMo9065j instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) viewMo9065j;
                        InterfaceC6754b interfaceC6754b2 = (InterfaceC6754b) compoundButton.getLayoutParams();
                        int iMo9068A = interfaceC6754b2.mo9068A();
                        int iMo9079Y = interfaceC6754b2.mo9079Y();
                        Drawable buttonDrawable = compoundButton.getButtonDrawable();
                        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
                        int minimumHeight = buttonDrawable == null ? 0 : buttonDrawable.getMinimumHeight();
                        if (iMo9068A == -1) {
                            iMo9068A = minimumWidth;
                        }
                        interfaceC6754b2.mo9075Q(iMo9068A);
                        if (iMo9079Y == -1) {
                            iMo9079Y = minimumHeight;
                        }
                        interfaceC6754b2.mo9070D(iMo9079Y);
                    }
                    InterfaceC6754b interfaceC6754b3 = (InterfaceC6754b) viewMo9065j.getLayoutParams();
                    if (interfaceC6754b3.mo9083s() == 4) {
                        c6755c.f22930n.add(Integer.valueOf(i17));
                    }
                    int iMo9082g = zMo9067l ? interfaceC6754b3.mo9082g() : interfaceC6754b3.mo9081e();
                    if (interfaceC6754b3.mo9072I() != -1.0f && mode == 1073741824) {
                        iMo9082g = Math.round(interfaceC6754b3.mo9072I() * size);
                    }
                    if (zMo9067l) {
                        iMo9061e = interfaceC6753a.mo9059c(i16, interfaceC6754b3.mo9078W() + interfaceC6754b3.mo9077T() + i19, iMo9082g);
                        int iMo9061e2 = interfaceC6753a.mo9061e(i11, interfaceC6754b3.mo9076R() + interfaceC6754b3.mo9069B() + paddingTop + paddingBottom + i21, interfaceC6754b3.mo9081e());
                        viewMo9065j.measure(iMo9061e, iMo9061e2);
                        m20326v(i17, iMo9061e, iMo9061e2, viewMo9065j);
                    } else {
                        int iMo9059c = interfaceC6753a.mo9059c(i11, interfaceC6754b3.mo9078W() + interfaceC6754b3.mo9077T() + paddingTop + paddingBottom + i21, interfaceC6754b3.mo9082g());
                        iMo9061e = interfaceC6753a.mo9061e(i16, interfaceC6754b3.mo9076R() + interfaceC6754b3.mo9069B() + i19, iMo9082g);
                        viewMo9065j.measure(iMo9059c, iMo9061e);
                        m20326v(i17, iMo9059c, iMo9061e, viewMo9065j);
                    }
                    interfaceC6753a.mo9062g(viewMo9065j, i17);
                    m20309c(viewMo9065j, i17);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo9065j.getMeasuredState());
                    int i24 = c6755c.f22921e;
                    int measuredWidth = (zMo9067l ? viewMo9065j.getMeasuredWidth() : viewMo9065j.getMeasuredHeight()) + (zMo9067l ? interfaceC6754b3.mo9077T() : interfaceC6754b3.mo9069B()) + (zMo9067l ? interfaceC6754b3.mo9078W() : interfaceC6754b3.mo9076R());
                    int size2 = arrayList.size();
                    if (interfaceC6753a.getFlexWrap() != 0) {
                        if (interfaceC6754b3.mo9073K()) {
                            interfaceC6754b = interfaceC6754b3;
                        } else {
                            if (mode == 0) {
                                interfaceC6754b = interfaceC6754b3;
                            } else {
                                interfaceC6754b = interfaceC6754b3;
                                int maxLine = interfaceC6753a.getMaxLine();
                                if (maxLine == -1 || maxLine > size2 + 1) {
                                    int iMo9066k = interfaceC6753a.mo9066k(viewMo9065j, i17, i22);
                                    if (iMo9066k > 0) {
                                        measuredWidth += iMo9066k;
                                    }
                                    if (size < i24 + measuredWidth) {
                                    }
                                }
                            }
                            i19 = i19;
                            arrayList = arrayList;
                            c6755c.f22924h += i18;
                            i22++;
                            i15 = i20;
                        }
                        if (c6755c.m9085a() > 0) {
                            arrayList = arrayList;
                            m20307a(arrayList, c6755c, i17 > 0 ? i17 - 1 : 0, i21);
                            i21 += c6755c.f22923g;
                        } else {
                            arrayList = arrayList;
                        }
                        if (zMo9067l) {
                            if (interfaceC6754b.mo9081e() == -1) {
                                viewMo9065j.measure(iMo9061e, interfaceC6753a.mo9061e(i11, interfaceC6754b.mo9076R() + interfaceC6754b.mo9069B() + interfaceC6753a.getPaddingBottom() + interfaceC6753a.getPaddingTop() + i21, interfaceC6754b.mo9081e()));
                                m20309c(viewMo9065j, i17);
                            }
                        } else if (interfaceC6754b.mo9082g() == -1) {
                            viewMo9065j.measure(interfaceC6753a.mo9059c(i11, interfaceC6754b.mo9078W() + interfaceC6754b.mo9077T() + interfaceC6753a.getPaddingRight() + interfaceC6753a.getPaddingLeft() + i21, interfaceC6754b.mo9082g()), iMo9061e);
                            m20309c(viewMo9065j, i17);
                        }
                        c6755c = new C6755c();
                        c6755c.f22924h = i18;
                        i19 = i19;
                        c6755c.f22921e = i19;
                        c6755c.f22931o = i17;
                        i15 = Integer.MIN_VALUE;
                        i22 = 0;
                    } else {
                        interfaceC6754b = interfaceC6754b3;
                        i19 = i19;
                        arrayList = arrayList;
                        c6755c.f22924h += i18;
                        i22++;
                        i15 = i20;
                    }
                    c6755c.f22933q |= interfaceC6754b.mo9071E() != 0.0f;
                    c6755c.f22934r |= interfaceC6754b.mo9084y() != 0.0f;
                    int[] iArr = this.f54119c;
                    if (iArr != null) {
                        iArr[i17] = arrayList.size();
                    }
                    c6755c.f22921e = (zMo9067l ? viewMo9065j.getMeasuredWidth() : viewMo9065j.getMeasuredHeight()) + (zMo9067l ? interfaceC6754b.mo9077T() : interfaceC6754b.mo9069B()) + (zMo9067l ? interfaceC6754b.mo9078W() : interfaceC6754b.mo9076R()) + c6755c.f22921e;
                    c6755c.f22926j = interfaceC6754b.mo9071E() + c6755c.f22926j;
                    c6755c.f22927k = interfaceC6754b.mo9084y() + c6755c.f22927k;
                    interfaceC6753a.mo9058b(viewMo9065j, i17, i22, c6755c);
                    int iMax = Math.max(i15, interfaceC6753a.mo9063h(viewMo9065j) + (zMo9067l ? viewMo9065j.getMeasuredHeight() : viewMo9065j.getMeasuredWidth()) + (zMo9067l ? interfaceC6754b.mo9069B() : interfaceC6754b.mo9077T()) + (zMo9067l ? interfaceC6754b.mo9076R() : interfaceC6754b.mo9078W()));
                    c6755c.f22923g = Math.max(c6755c.f22923g, iMax);
                    if (zMo9067l) {
                        if (interfaceC6753a.getFlexWrap() != 2) {
                            c6755c.f22928l = Math.max(c6755c.f22928l, interfaceC6754b.mo9069B() + viewMo9065j.getBaseline());
                        } else {
                            c6755c.f22928l = Math.max(c6755c.f22928l, interfaceC6754b.mo9076R() + (viewMo9065j.getMeasuredHeight() - viewMo9065j.getBaseline()));
                        }
                    }
                    if (i17 == i23 - 1 && c6755c.m9085a() != 0) {
                        m20307a(arrayList, c6755c, i17, i21);
                        i21 += c6755c.f22923g;
                    }
                    if (i14 != -1 && arrayList.size() > 0) {
                        if (((C6755c) C2533x.m4042b(1, arrayList)).f22932p >= i14 && i17 >= i14 && !z12) {
                            i21 = -c6755c.f22923g;
                            z10 = true;
                        }
                        if (i21 <= i12 && z10) {
                            break;
                        } else {
                            i20 = iMax;
                        }
                    }
                    z10 = z12;
                    if (i21 <= i12) {
                    }
                    i20 = iMax;
                }
                i17++;
                z12 = z10;
                flexItemCount = i23;
                i18 = 1;
                i16 = i10;
            } else if (i17 == i23 - 1 && c6755c.m9085a() != 0) {
                m20307a(arrayList, c6755c, i17, i21);
            }
            z10 = z12;
            i17++;
            z12 = z10;
            flexItemCount = i23;
            i18 = 1;
            i16 = i10;
        }
        aVar.f54123b = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m20309c(View view, int i10) {
        boolean z10;
        InterfaceC6754b interfaceC6754b = (InterfaceC6754b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z11 = true;
        if (measuredWidth >= interfaceC6754b.mo9068A()) {
            if (measuredWidth > interfaceC6754b.mo9074N()) {
                measuredWidth = interfaceC6754b.mo9074N();
            } else {
                z10 = false;
            }
            if (measuredHeight < interfaceC6754b.mo9079Y()) {
                measuredHeight = interfaceC6754b.mo9079Y();
            } else if (measuredHeight > interfaceC6754b.mo9080Z()) {
                measuredHeight = interfaceC6754b.mo9080Z();
            } else {
                z11 = z10;
            }
            if (z11) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, C16311C.BUFFER_FLAG_ENCRYPTED);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, C16311C.BUFFER_FLAG_ENCRYPTED);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                m20326v(i10, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f54117a.mo9062g(view, i10);
            }
        }
        measuredWidth = interfaceC6754b.mo9068A();
        z10 = true;
        if (measuredHeight < interfaceC6754b.mo9079Y()) {
            measuredHeight = interfaceC6754b.mo9079Y();
        } else if (measuredHeight > interfaceC6754b.mo9080Z()) {
            measuredHeight = interfaceC6754b.mo9080Z();
        } else {
            z11 = z10;
        }
        if (z11) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, C16311C.BUFFER_FLAG_ENCRYPTED);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, C16311C.BUFFER_FLAG_ENCRYPTED);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            m20326v(i10, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.f54117a.mo9062g(view, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20310d(int i10, List list) {
        int i11 = this.f54119c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.f54119c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.f54120d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m20311f(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC6754b interfaceC6754b = (InterfaceC6754b) this.f54117a.mo9060d(i11).getLayoutParams();
            b bVar = new b();
            bVar.f54125b = interfaceC6754b.getOrder();
            bVar.f54124a = i11;
            arrayList.add(bVar);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m20312g(int i10, int i11, int i12) {
        int mode;
        int size;
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int flexDirection = interfaceC6753a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(C1357c.m2282a(flexDirection, "Invalid flex direction: "));
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        }
        List<C6755c> flexLinesInternal = interfaceC6753a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = interfaceC6753a.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f22923g = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = interfaceC6753a.getAlignContent();
                if (alignContent == 1) {
                    C6755c c6755c = new C6755c();
                    c6755c.f22923g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, c6755c);
                    return;
                }
                if (alignContent == 2) {
                    interfaceC6753a.setFlexLines(m20305e(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f10 = 0.0f;
                    while (i13 < size4) {
                        arrayList.add(flexLinesInternal.get(i13));
                        if (i13 != flexLinesInternal.size() - 1) {
                            C6755c c6755c2 = new C6755c();
                            if (i13 == flexLinesInternal.size() - 2) {
                                c6755c2.f22923g = Math.round(f10 + size3);
                                f10 = 0.0f;
                            } else {
                                c6755c2.f22923g = Math.round(size3);
                            }
                            int i14 = c6755c2.f22923g;
                            float f11 = (size3 - i14) + f10;
                            if (f11 > 1.0f) {
                                c6755c2.f22923g = i14 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                c6755c2.f22923g = i14 - 1;
                                f11 += 1.0f;
                            }
                            f10 = f11;
                            arrayList.add(c6755c2);
                        }
                        i13++;
                    }
                    interfaceC6753a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        interfaceC6753a.setFlexLines(m20305e(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C6755c c6755c3 = new C6755c();
                    c6755c3.f22923g = size5;
                    for (C6755c c6755c4 : flexLinesInternal) {
                        arrayList2.add(c6755c3);
                        arrayList2.add(c6755c4);
                        arrayList2.add(c6755c3);
                    }
                    interfaceC6753a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i13 < size7) {
                        C6755c c6755c5 = flexLinesInternal.get(i13);
                        float f13 = c6755c5.f22923g + size6;
                        if (i13 == flexLinesInternal.size() - 1) {
                            f13 += f12;
                            f12 = 0.0f;
                        }
                        int iRound = Math.round(f13);
                        float f14 = (f13 - iRound) + f12;
                        if (f14 > 1.0f) {
                            iRound++;
                            f14 -= 1.0f;
                        } else if (f14 < -1.0f) {
                            iRound--;
                            f14 += 1.0f;
                        }
                        f12 = f14;
                        c6755c5.f22923g = iRound;
                        i13++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m20313h(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        C16477a c16477a;
        int i13;
        int i14;
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int flexItemCount = interfaceC6753a.getFlexItemCount();
        boolean[] zArr = this.f54118b;
        if (zArr == null) {
            this.f54118b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.f54118b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i12 >= interfaceC6753a.getFlexItemCount()) {
            return;
        }
        int flexDirection = interfaceC6753a.getFlexDirection();
        int flexDirection2 = interfaceC6753a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = interfaceC6753a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = interfaceC6753a.getPaddingLeft();
            paddingRight = interfaceC6753a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(C1357c.m2282a(flexDirection, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                size = interfaceC6753a.getLargestMainSize();
            }
            paddingLeft = interfaceC6753a.getPaddingTop();
            paddingRight = interfaceC6753a.getPaddingBottom();
        }
        int i15 = paddingRight + paddingLeft;
        int i16 = size;
        int[] iArr = this.f54119c;
        int i17 = iArr != null ? iArr[i12] : 0;
        List<C6755c> flexLinesInternal = interfaceC6753a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i17 < size2) {
            C6755c c6755c = flexLinesInternal.get(i17);
            int i18 = c6755c.f22921e;
            if (i18 >= i16 || !c6755c.f22933q) {
                c16477a = this;
                i13 = i10;
                i14 = i11;
                if (i18 > i16 && c6755c.f22934r) {
                    c16477a.m20322q(i13, i14, c6755c, i16, i15, false);
                }
            } else {
                c16477a = this;
                i13 = i10;
                i14 = i11;
                c16477a.m20317l(i13, i14, c6755c, i16, i15, false);
            }
            i17++;
            this = c16477a;
            i10 = i13;
            i11 = i14;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m20314i(int i10) {
        int[] iArr = this.f54119c;
        if (iArr == null) {
            this.f54119c = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.f54119c = Arrays.copyOf(this.f54119c, Math.max(iArr.length * 2, i10));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m20315j(int i10) {
        long[] jArr = this.f54120d;
        if (jArr == null) {
            this.f54120d = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f54120d = Arrays.copyOf(this.f54120d, Math.max(jArr.length * 2, i10));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m20316k(int i10) {
        long[] jArr = this.f54121e;
        if (jArr == null) {
            this.f54121e = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f54121e = Arrays.copyOf(this.f54121e, Math.max(jArr.length * 2, i10));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m20317l(int i10, int i11, C6755c c6755c, int i12, int i13, boolean z10) {
        int i14;
        float f10;
        float f11;
        int iMax;
        double d10;
        double d11;
        float f12 = c6755c.f22926j;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i12 < (i14 = c6755c.f22921e)) {
            return;
        }
        float f14 = (i12 - i14) / f12;
        c6755c.f22921e = i13 + c6755c.f22922f;
        if (!z10) {
            c6755c.f22923g = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f15 = 0.0f;
        while (i15 < c6755c.f22924h) {
            int i17 = c6755c.f22931o + i15;
            InterfaceC6753a interfaceC6753a = this.f54117a;
            View viewMo9065j = interfaceC6753a.mo9065j(i17);
            if (viewMo9065j == null || viewMo9065j.getVisibility() == 8) {
                f10 = f13;
                f11 = f14;
                z11 = z11;
            } else {
                InterfaceC6754b interfaceC6754b = (InterfaceC6754b) viewMo9065j.getLayoutParams();
                int flexDirection = interfaceC6753a.getFlexDirection();
                f10 = f13;
                if (flexDirection == 0 || flexDirection == 1) {
                    f11 = f14;
                    boolean z12 = z11;
                    int measuredWidth = viewMo9065j.getMeasuredWidth();
                    long[] jArr = this.f54121e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i17];
                    }
                    int measuredHeight = viewMo9065j.getMeasuredHeight();
                    long[] jArr2 = this.f54121e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i17] >> 32);
                    }
                    if (this.f54118b[i17] || interfaceC6754b.mo9071E() <= f10) {
                        z11 = z12;
                    } else {
                        float fMo9071E = (interfaceC6754b.mo9071E() * f11) + measuredWidth;
                        if (i15 == c6755c.f22924h - 1) {
                            fMo9071E += f15;
                            f15 = f10;
                        }
                        int iRound = Math.round(fMo9071E);
                        if (iRound > interfaceC6754b.mo9074N()) {
                            iRound = interfaceC6754b.mo9074N();
                            this.f54118b[i17] = true;
                            c6755c.f22926j -= interfaceC6754b.mo9071E();
                            z11 = true;
                        } else {
                            float f16 = (fMo9071E - iRound) + f15;
                            double d12 = f16;
                            if (d12 > 1.0d) {
                                iRound++;
                                d10 = d12 - 1.0d;
                            } else {
                                if (d12 < -1.0d) {
                                    iRound--;
                                    d10 = d12 + 1.0d;
                                }
                                f15 = f16;
                                z11 = z12;
                            }
                            f16 = (float) d10;
                            f15 = f16;
                            z11 = z12;
                        }
                        int iM20318m = m20318m(i11, interfaceC6754b, c6755c.f22929m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, C16311C.BUFFER_FLAG_ENCRYPTED);
                        viewMo9065j.measure(iMakeMeasureSpec, iM20318m);
                        int measuredWidth2 = viewMo9065j.getMeasuredWidth();
                        int measuredHeight2 = viewMo9065j.getMeasuredHeight();
                        m20326v(i17, iMakeMeasureSpec, iM20318m, viewMo9065j);
                        interfaceC6753a.mo9062g(viewMo9065j, i17);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, interfaceC6753a.mo9063h(viewMo9065j) + interfaceC6754b.mo9076R() + interfaceC6754b.mo9069B() + measuredHeight);
                    c6755c.f22921e = interfaceC6754b.mo9078W() + interfaceC6754b.mo9077T() + measuredWidth + c6755c.f22921e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo9065j.getMeasuredHeight();
                    long[] jArr3 = this.f54121e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i17] >> 32);
                    }
                    int measuredWidth3 = viewMo9065j.getMeasuredWidth();
                    long[] jArr4 = this.f54121e;
                    f11 = f14;
                    boolean z13 = z11;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i17];
                    }
                    if (this.f54118b[i17] || interfaceC6754b.mo9071E() <= f10) {
                        z11 = z13;
                    } else {
                        float fMo9071E2 = (interfaceC6754b.mo9071E() * f11) + measuredHeight3;
                        if (i15 == c6755c.f22924h - 1) {
                            fMo9071E2 += f15;
                            f15 = f10;
                        }
                        int iRound2 = Math.round(fMo9071E2);
                        if (iRound2 > interfaceC6754b.mo9080Z()) {
                            iRound2 = interfaceC6754b.mo9080Z();
                            this.f54118b[i17] = true;
                            c6755c.f22926j -= interfaceC6754b.mo9071E();
                            z11 = true;
                        } else {
                            float f17 = (fMo9071E2 - iRound2) + f15;
                            double d13 = f17;
                            if (d13 > 1.0d) {
                                iRound2++;
                                d11 = d13 - 1.0d;
                            } else {
                                if (d13 < -1.0d) {
                                    iRound2--;
                                    d11 = d13 + 1.0d;
                                }
                                f15 = f17;
                                z11 = z13;
                            }
                            f17 = (float) d11;
                            f15 = f17;
                            z11 = z13;
                        }
                        int iM20319n = m20319n(i10, interfaceC6754b, c6755c.f22929m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, C16311C.BUFFER_FLAG_ENCRYPTED);
                        viewMo9065j.measure(iM20319n, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo9065j.getMeasuredWidth();
                        int measuredHeight4 = viewMo9065j.getMeasuredHeight();
                        m20326v(i17, iM20319n, iMakeMeasureSpec2, viewMo9065j);
                        interfaceC6753a.mo9062g(viewMo9065j, i17);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, interfaceC6753a.mo9063h(viewMo9065j) + interfaceC6754b.mo9078W() + interfaceC6754b.mo9077T() + measuredWidth3);
                    c6755c.f22921e = interfaceC6754b.mo9076R() + interfaceC6754b.mo9069B() + measuredHeight3 + c6755c.f22921e;
                }
                c6755c.f22923g = Math.max(c6755c.f22923g, iMax);
                i16 = iMax;
            }
            i15++;
            f13 = f10;
            f14 = f11;
        }
        if (!z11 || i14 == c6755c.f22921e) {
            return;
        }
        m20317l(i10, i11, c6755c, i12, i13, true);
    }

    /* JADX INFO: renamed from: m */
    public final int m20318m(int i10, InterfaceC6754b interfaceC6754b, int i11) {
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int iMo9061e = interfaceC6753a.mo9061e(i10, interfaceC6754b.mo9076R() + interfaceC6754b.mo9069B() + interfaceC6753a.getPaddingBottom() + interfaceC6753a.getPaddingTop() + i11, interfaceC6754b.mo9081e());
        int size = View.MeasureSpec.getSize(iMo9061e);
        if (size > interfaceC6754b.mo9080Z()) {
            return View.MeasureSpec.makeMeasureSpec(interfaceC6754b.mo9080Z(), View.MeasureSpec.getMode(iMo9061e));
        }
        return size < interfaceC6754b.mo9079Y() ? View.MeasureSpec.makeMeasureSpec(interfaceC6754b.mo9079Y(), View.MeasureSpec.getMode(iMo9061e)) : iMo9061e;
    }

    /* JADX INFO: renamed from: n */
    public final int m20319n(int i10, InterfaceC6754b interfaceC6754b, int i11) {
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int iMo9059c = interfaceC6753a.mo9059c(i10, interfaceC6754b.mo9078W() + interfaceC6754b.mo9077T() + interfaceC6753a.getPaddingRight() + interfaceC6753a.getPaddingLeft() + i11, interfaceC6754b.mo9082g());
        int size = View.MeasureSpec.getSize(iMo9059c);
        if (size > interfaceC6754b.mo9074N()) {
            return View.MeasureSpec.makeMeasureSpec(interfaceC6754b.mo9074N(), View.MeasureSpec.getMode(iMo9059c));
        }
        return size < interfaceC6754b.mo9068A() ? View.MeasureSpec.makeMeasureSpec(interfaceC6754b.mo9068A(), View.MeasureSpec.getMode(iMo9059c)) : iMo9059c;
    }

    /* JADX INFO: renamed from: o */
    public final void m20320o(View view, C6755c c6755c, int i10, int i11, int i12, int i13) {
        InterfaceC6754b interfaceC6754b = (InterfaceC6754b) view.getLayoutParams();
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int alignItems = interfaceC6753a.getAlignItems();
        if (interfaceC6754b.mo9083s() != -1) {
            alignItems = interfaceC6754b.mo9083s();
        }
        int i14 = c6755c.f22923g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (interfaceC6753a.getFlexWrap() != 2) {
                    int i15 = i11 + i14;
                    view.layout(i10, (i15 - view.getMeasuredHeight()) - interfaceC6754b.mo9076R(), i12, i15 - interfaceC6754b.mo9076R());
                    return;
                }
                int measuredHeight = view.getMeasuredHeight();
                int iMo9069B = interfaceC6754b.mo9069B() + measuredHeight + (i11 - i14);
                int measuredHeight2 = view.getMeasuredHeight();
                view.layout(i10, iMo9069B, i12, interfaceC6754b.mo9069B() + measuredHeight2 + (i13 - i14));
                return;
            }
            if (alignItems == 2) {
                int iMo9069B2 = ((interfaceC6754b.mo9069B() + (i14 - view.getMeasuredHeight())) - interfaceC6754b.mo9076R()) / 2;
                if (interfaceC6753a.getFlexWrap() != 2) {
                    int i16 = i11 + iMo9069B2;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                } else {
                    int i17 = i11 - iMo9069B2;
                    view.layout(i10, i17, i12, view.getMeasuredHeight() + i17);
                    return;
                }
            }
            if (alignItems == 3) {
                if (interfaceC6753a.getFlexWrap() != 2) {
                    int iMax = Math.max(c6755c.f22928l - view.getBaseline(), interfaceC6754b.mo9069B());
                    view.layout(i10, i11 + iMax, i12, i13 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (c6755c.f22928l - view.getMeasuredHeight()), interfaceC6754b.mo9076R());
                    view.layout(i10, i11 - iMax2, i12, i13 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (interfaceC6753a.getFlexWrap() != 2) {
            view.layout(i10, interfaceC6754b.mo9069B() + i11, i12, interfaceC6754b.mo9069B() + i13);
        } else {
            view.layout(i10, i11 - interfaceC6754b.mo9076R(), i12, i13 - interfaceC6754b.mo9076R());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m20321p(View view, C6755c c6755c, boolean z10, int i10, int i11, int i12, int i13) {
        InterfaceC6754b interfaceC6754b = (InterfaceC6754b) view.getLayoutParams();
        int alignItems = this.f54117a.getAlignItems();
        if (interfaceC6754b.mo9083s() != -1) {
            alignItems = interfaceC6754b.mo9083s();
        }
        int i14 = c6755c.f22923g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z10) {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - interfaceC6754b.mo9078W(), i11, ((i12 + i14) - view.getMeasuredWidth()) - interfaceC6754b.mo9078W(), i13);
                    return;
                }
                int measuredWidth = view.getMeasuredWidth();
                view.layout(interfaceC6754b.mo9077T() + measuredWidth + (i10 - i14), i11, interfaceC6754b.mo9077T() + view.getMeasuredWidth() + (i12 - i14), i13);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i14 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z10) {
                    view.layout(i10 - marginStart, i11, i12 - marginStart, i13);
                    return;
                } else {
                    view.layout(i10 + marginStart, i11, i12 + marginStart, i13);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z10) {
            view.layout(i10 - interfaceC6754b.mo9078W(), i11, i12 - interfaceC6754b.mo9078W(), i13);
        } else {
            view.layout(interfaceC6754b.mo9077T() + i10, i11, interfaceC6754b.mo9077T() + i12, i13);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m20322q(int i10, int i11, C6755c c6755c, int i12, int i13, boolean z10) {
        float f10;
        int iMax;
        int i14 = c6755c.f22921e;
        float f11 = c6755c.f22927k;
        float f12 = 0.0f;
        if (f11 <= 0.0f || i12 > i14) {
            return;
        }
        float f13 = (i14 - i12) / f11;
        c6755c.f22921e = i13 + c6755c.f22922f;
        if (!z10) {
            c6755c.f22923g = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f14 = 0.0f;
        while (i15 < c6755c.f22924h) {
            int i17 = c6755c.f22931o + i15;
            InterfaceC6753a interfaceC6753a = this.f54117a;
            View viewMo9065j = interfaceC6753a.mo9065j(i17);
            if (viewMo9065j == null || viewMo9065j.getVisibility() == 8) {
                f10 = f12;
            } else {
                InterfaceC6754b interfaceC6754b = (InterfaceC6754b) viewMo9065j.getLayoutParams();
                int flexDirection = interfaceC6753a.getFlexDirection();
                f10 = f12;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMo9065j.getMeasuredWidth();
                    long[] jArr = this.f54121e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i17];
                    }
                    int measuredHeight = viewMo9065j.getMeasuredHeight();
                    long[] jArr2 = this.f54121e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i17] >> 32);
                    }
                    if (!this.f54118b[i17] && interfaceC6754b.mo9084y() > f10) {
                        float fMo9084y = measuredWidth - (interfaceC6754b.mo9084y() * f13);
                        if (i15 == c6755c.f22924h - 1) {
                            fMo9084y += f14;
                            f14 = f10;
                        }
                        int iRound = Math.round(fMo9084y);
                        if (iRound < interfaceC6754b.mo9068A()) {
                            iRound = interfaceC6754b.mo9068A();
                            this.f54118b[i17] = true;
                            c6755c.f22927k -= interfaceC6754b.mo9084y();
                            z11 = true;
                        } else {
                            float f15 = (fMo9084y - iRound) + f14;
                            double d10 = f15;
                            if (d10 > 1.0d) {
                                iRound++;
                                f15 -= 1.0f;
                            } else if (d10 < -1.0d) {
                                iRound--;
                                f15 += 1.0f;
                            }
                            f14 = f15;
                        }
                        int iM20318m = m20318m(i11, interfaceC6754b, c6755c.f22929m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, C16311C.BUFFER_FLAG_ENCRYPTED);
                        viewMo9065j.measure(iMakeMeasureSpec, iM20318m);
                        int measuredWidth2 = viewMo9065j.getMeasuredWidth();
                        int measuredHeight2 = viewMo9065j.getMeasuredHeight();
                        m20326v(i17, iMakeMeasureSpec, iM20318m, viewMo9065j);
                        interfaceC6753a.mo9062g(viewMo9065j, i17);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, interfaceC6753a.mo9063h(viewMo9065j) + interfaceC6754b.mo9076R() + interfaceC6754b.mo9069B() + measuredHeight);
                    c6755c.f22921e = interfaceC6754b.mo9078W() + interfaceC6754b.mo9077T() + measuredWidth + c6755c.f22921e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo9065j.getMeasuredHeight();
                    long[] jArr3 = this.f54121e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i17] >> 32);
                    }
                    int measuredWidth3 = viewMo9065j.getMeasuredWidth();
                    long[] jArr4 = this.f54121e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i17];
                    }
                    if (!this.f54118b[i17] && interfaceC6754b.mo9084y() > f10) {
                        float fMo9084y2 = measuredHeight3 - (interfaceC6754b.mo9084y() * f13);
                        if (i15 == c6755c.f22924h - 1) {
                            fMo9084y2 += f14;
                            f14 = f10;
                        }
                        int iRound2 = Math.round(fMo9084y2);
                        if (iRound2 < interfaceC6754b.mo9079Y()) {
                            iRound2 = interfaceC6754b.mo9079Y();
                            this.f54118b[i17] = true;
                            c6755c.f22927k -= interfaceC6754b.mo9084y();
                            z11 = true;
                        } else {
                            float f16 = (fMo9084y2 - iRound2) + f14;
                            double d11 = f16;
                            if (d11 > 1.0d) {
                                iRound2++;
                                f16 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iRound2--;
                                f16 += 1.0f;
                            }
                            f14 = f16;
                        }
                        int iM20319n = m20319n(i10, interfaceC6754b, c6755c.f22929m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, C16311C.BUFFER_FLAG_ENCRYPTED);
                        viewMo9065j.measure(iM20319n, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo9065j.getMeasuredWidth();
                        int measuredHeight4 = viewMo9065j.getMeasuredHeight();
                        m20326v(i17, iM20319n, iMakeMeasureSpec2, viewMo9065j);
                        interfaceC6753a.mo9062g(viewMo9065j, i17);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, interfaceC6753a.mo9063h(viewMo9065j) + interfaceC6754b.mo9078W() + interfaceC6754b.mo9077T() + measuredWidth3);
                    c6755c.f22921e = interfaceC6754b.mo9076R() + interfaceC6754b.mo9069B() + measuredHeight3 + c6755c.f22921e;
                }
                c6755c.f22923g = Math.max(c6755c.f22923g, iMax);
                i16 = iMax;
            }
            i15++;
            f12 = f10;
        }
        if (!z11 || i14 == c6755c.f22921e) {
            return;
        }
        m20322q(i10, i11, c6755c, i12, i13, true);
    }

    /* JADX INFO: renamed from: s */
    public final void m20323s(View view, int i10, int i11) {
        InterfaceC6754b interfaceC6754b = (InterfaceC6754b) view.getLayoutParams();
        int iMo9077T = (i10 - interfaceC6754b.mo9077T()) - interfaceC6754b.mo9078W();
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int iMin = Math.min(Math.max(iMo9077T - interfaceC6753a.mo9063h(view), interfaceC6754b.mo9068A()), interfaceC6754b.mo9074N());
        long[] jArr = this.f54121e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i11] >> 32) : view.getMeasuredHeight(), C16311C.BUFFER_FLAG_ENCRYPTED);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, C16311C.BUFFER_FLAG_ENCRYPTED);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m20326v(i11, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        interfaceC6753a.mo9062g(view, i11);
    }

    /* JADX INFO: renamed from: t */
    public final void m20324t(View view, int i10, int i11) {
        InterfaceC6754b interfaceC6754b = (InterfaceC6754b) view.getLayoutParams();
        int iMo9069B = (i10 - interfaceC6754b.mo9069B()) - interfaceC6754b.mo9076R();
        InterfaceC6753a interfaceC6753a = this.f54117a;
        int iMin = Math.min(Math.max(iMo9069B - interfaceC6753a.mo9063h(view), interfaceC6754b.mo9079Y()), interfaceC6754b.mo9080Z());
        long[] jArr = this.f54121e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i11] : view.getMeasuredWidth(), C16311C.BUFFER_FLAG_ENCRYPTED);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, C16311C.BUFFER_FLAG_ENCRYPTED);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m20326v(i11, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        interfaceC6753a.mo9062g(view, i11);
    }

    /* JADX INFO: renamed from: u */
    public final void m20325u(int i10) {
        View viewMo9065j;
        InterfaceC6753a interfaceC6753a = this.f54117a;
        if (i10 >= interfaceC6753a.getFlexItemCount()) {
            return;
        }
        int flexDirection = interfaceC6753a.getFlexDirection();
        if (interfaceC6753a.getAlignItems() != 4) {
            for (C6755c c6755c : interfaceC6753a.getFlexLinesInternal()) {
                for (Integer num : c6755c.f22930n) {
                    View viewMo9065j2 = interfaceC6753a.mo9065j(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m20324t(viewMo9065j2, c6755c.f22923g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(C1357c.m2282a(flexDirection, "Invalid flex direction: "));
                        }
                        m20323s(viewMo9065j2, c6755c.f22923g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f54119c;
        List<C6755c> flexLinesInternal = interfaceC6753a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
            C6755c c6755c2 = flexLinesInternal.get(i11);
            int i12 = c6755c2.f22924h;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = c6755c2.f22931o + i13;
                if (i13 < interfaceC6753a.getFlexItemCount() && (viewMo9065j = interfaceC6753a.mo9065j(i14)) != null && viewMo9065j.getVisibility() != 8) {
                    InterfaceC6754b interfaceC6754b = (InterfaceC6754b) viewMo9065j.getLayoutParams();
                    if (interfaceC6754b.mo9083s() == -1 || interfaceC6754b.mo9083s() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m20324t(viewMo9065j, c6755c2.f22923g, i14);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException(C1357c.m2282a(flexDirection, "Invalid flex direction: "));
                            }
                            m20323s(viewMo9065j, c6755c2.f22923g, i14);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m20326v(int i10, int i11, int i12, View view) {
        long[] jArr = this.f54120d;
        if (jArr != null) {
            jArr[i10] = (((long) i11) & 4294967295L) | (((long) i12) << 32);
        }
        long[] jArr2 = this.f54121e;
        if (jArr2 != null) {
            jArr2[i10] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & 4294967295L);
        }
    }
}
