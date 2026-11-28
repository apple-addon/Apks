package com.google.android.flexbox;

import J3.C1366x;
import Ud.c;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ud.a f52687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f52688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f52689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f52690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f52691e;

    /* JADX INFO: renamed from: com.google.android.flexbox.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0628a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<c> f52692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52693b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52695b;

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            int i10 = this.f52695b;
            int i11 = bVar2.f52695b;
            return i10 != i11 ? i10 - i11 : this.f52694a - bVar2.f52694a;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Order{order=");
            sb2.append(this.f52695b);
            sb2.append(", index=");
            return C1366x.d(sb2, this.f52694a, '}');
        }
    }

    public a(Ud.a aVar) {
        this.f52687a = aVar;
    }

    public static ArrayList e(int i10, int i11, List list) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        cVar.f22633g = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add((c) list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i10, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i12 = bVar.f52694a;
            iArr[i11] = i12;
            sparseIntArray.append(i12, bVar.f52695b);
            i11++;
        }
        return iArr;
    }

    public final void a(List<c> list, c cVar, int i10, int i11) {
        cVar.f22638m = i11;
        this.f52687a.i(cVar);
        cVar.f22641p = i10;
        list.add(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    public final void b(C0628a c0628a, int i10, int i11, int i12, int i13, int i14, List<c> list) {
        int iE;
        Ud.b bVar;
        int i15;
        boolean z10;
        int i16 = i10;
        Ud.a aVar = this.f52687a;
        boolean zL = aVar.l();
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        List<c> arrayList = list == null ? new ArrayList<>() : list;
        c0628a.f52692a = arrayList;
        boolean z11 = i14 == -1;
        int paddingStart = zL ? aVar.getPaddingStart() : aVar.getPaddingTop();
        int paddingEnd = zL ? aVar.getPaddingEnd() : aVar.getPaddingBottom();
        int paddingTop = zL ? aVar.getPaddingTop() : aVar.getPaddingStart();
        int paddingBottom = zL ? aVar.getPaddingBottom() : aVar.getPaddingEnd();
        c cVar = new c();
        int i17 = i13;
        int i18 = 1;
        cVar.f22640o = i17;
        int i19 = paddingStart + paddingEnd;
        cVar.f22631e = i19;
        int flexItemCount = aVar.getFlexItemCount();
        boolean z12 = z11;
        int i20 = Integer.MIN_VALUE;
        int iCombineMeasuredStates = 0;
        int i21 = 0;
        int i22 = 0;
        while (i17 < flexItemCount) {
            int i23 = flexItemCount;
            View viewJ = aVar.j(i17);
            if (viewJ != null) {
                if (viewJ.getVisibility() == 8) {
                    cVar.f22635i++;
                    cVar.f22634h++;
                    if (i17 == i23 - 1 && cVar.a() != 0) {
                        a(arrayList, cVar, i17, i21);
                    }
                } else {
                    if (viewJ instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) viewJ;
                        Ud.b bVar2 = (Ud.b) compoundButton.getLayoutParams();
                        int iA = bVar2.A();
                        int iY = bVar2.Y();
                        Drawable buttonDrawable = compoundButton.getButtonDrawable();
                        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
                        int minimumHeight = buttonDrawable == null ? 0 : buttonDrawable.getMinimumHeight();
                        if (iA == -1) {
                            iA = minimumWidth;
                        }
                        bVar2.Q(iA);
                        if (iY == -1) {
                            iY = minimumHeight;
                        }
                        bVar2.D(iY);
                    }
                    Ud.b bVar3 = (Ud.b) viewJ.getLayoutParams();
                    if (bVar3.s() == 4) {
                        cVar.f22639n.add(Integer.valueOf(i17));
                    }
                    int iG = zL ? bVar3.g() : bVar3.e();
                    if (bVar3.I() != -1.0f && mode == 1073741824) {
                        iG = Math.round(bVar3.I() * size);
                    }
                    if (zL) {
                        iE = aVar.c(i16, bVar3.W() + bVar3.T() + i19, iG);
                        int iE2 = aVar.e(i11, bVar3.R() + bVar3.B() + paddingTop + paddingBottom + i21, bVar3.e());
                        viewJ.measure(iE, iE2);
                        v(i17, iE, iE2, viewJ);
                    } else {
                        int iC = aVar.c(i11, bVar3.W() + bVar3.T() + paddingTop + paddingBottom + i21, bVar3.g());
                        iE = aVar.e(i16, bVar3.R() + bVar3.B() + i19, iG);
                        viewJ.measure(iC, iE);
                        v(i17, iC, iE, viewJ);
                    }
                    aVar.g(viewJ, i17);
                    c(viewJ, i17);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewJ.getMeasuredState());
                    int i24 = cVar.f22631e;
                    int measuredWidth = (zL ? viewJ.getMeasuredWidth() : viewJ.getMeasuredHeight()) + (zL ? bVar3.T() : bVar3.B()) + (zL ? bVar3.W() : bVar3.R());
                    int size2 = arrayList.size();
                    if (aVar.getFlexWrap() != 0) {
                        if (bVar3.K()) {
                            bVar = bVar3;
                        } else {
                            if (mode == 0) {
                                bVar = bVar3;
                            } else {
                                bVar = bVar3;
                                int maxLine = aVar.getMaxLine();
                                if (maxLine == -1 || maxLine > size2 + 1) {
                                    int iK = aVar.k(viewJ, i17, i22);
                                    if (iK > 0) {
                                        measuredWidth += iK;
                                    }
                                    if (size < i24 + measuredWidth) {
                                    }
                                }
                            }
                            i19 = i19;
                            arrayList = arrayList;
                            cVar.f22634h += i18;
                            i22++;
                            i15 = i20;
                        }
                        if (cVar.a() > 0) {
                            arrayList = arrayList;
                            a(arrayList, cVar, i17 > 0 ? i17 - 1 : 0, i21);
                            i21 += cVar.f22633g;
                        } else {
                            arrayList = arrayList;
                        }
                        if (zL) {
                            if (bVar.e() == -1) {
                                viewJ.measure(iE, aVar.e(i11, bVar.R() + bVar.B() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i21, bVar.e()));
                                c(viewJ, i17);
                            }
                        } else if (bVar.g() == -1) {
                            viewJ.measure(aVar.c(i11, bVar.W() + bVar.T() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i21, bVar.g()), iE);
                            c(viewJ, i17);
                        }
                        cVar = new c();
                        cVar.f22634h = i18;
                        i19 = i19;
                        cVar.f22631e = i19;
                        cVar.f22640o = i17;
                        i15 = Integer.MIN_VALUE;
                        i22 = 0;
                    } else {
                        bVar = bVar3;
                        i19 = i19;
                        arrayList = arrayList;
                        cVar.f22634h += i18;
                        i22++;
                        i15 = i20;
                    }
                    cVar.f22642q |= bVar.E() != 0.0f;
                    cVar.f22643r |= bVar.y() != 0.0f;
                    int[] iArr = this.f52689c;
                    if (iArr != null) {
                        iArr[i17] = arrayList.size();
                    }
                    cVar.f22631e = (zL ? viewJ.getMeasuredWidth() : viewJ.getMeasuredHeight()) + (zL ? bVar.T() : bVar.B()) + (zL ? bVar.W() : bVar.R()) + cVar.f22631e;
                    cVar.f22636j = bVar.E() + cVar.f22636j;
                    cVar.f22637k = bVar.y() + cVar.f22637k;
                    aVar.b(viewJ, i17, i22, cVar);
                    int iMax = Math.max(i15, aVar.h(viewJ) + (zL ? viewJ.getMeasuredHeight() : viewJ.getMeasuredWidth()) + (zL ? bVar.B() : bVar.T()) + (zL ? bVar.R() : bVar.W()));
                    cVar.f22633g = Math.max(cVar.f22633g, iMax);
                    if (zL) {
                        if (aVar.getFlexWrap() != 2) {
                            cVar.l = Math.max(cVar.l, bVar.B() + viewJ.getBaseline());
                        } else {
                            cVar.l = Math.max(cVar.l, bVar.R() + (viewJ.getMeasuredHeight() - viewJ.getBaseline()));
                        }
                    }
                    if (i17 == i23 - 1 && cVar.a() != 0) {
                        a(arrayList, cVar, i17, i21);
                        i21 += cVar.f22633g;
                    }
                    if (i14 != -1 && arrayList.size() > 0) {
                        if (((c) C1366x.b(1, arrayList)).f22641p >= i14 && i17 >= i14 && !z12) {
                            i21 = -cVar.f22633g;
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
            } else if (i17 == i23 - 1 && cVar.a() != 0) {
                a(arrayList, cVar, i17, i21);
            }
            z10 = z12;
            i17++;
            z12 = z10;
            flexItemCount = i23;
            i18 = 1;
            i16 = i10;
        }
        c0628a.f52693b = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void c(View view, int i10) {
        boolean z10;
        Ud.b bVar = (Ud.b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z11 = true;
        if (measuredWidth >= bVar.A()) {
            if (measuredWidth > bVar.N()) {
                measuredWidth = bVar.N();
            } else {
                z10 = false;
            }
            if (measuredHeight < bVar.Y()) {
                measuredHeight = bVar.Y();
            } else if (measuredHeight > bVar.Z()) {
                measuredHeight = bVar.Z();
            } else {
                z11 = z10;
            }
            if (z11) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, C.BUFFER_FLAG_ENCRYPTED);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, C.BUFFER_FLAG_ENCRYPTED);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                v(i10, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f52687a.g(view, i10);
            }
        }
        measuredWidth = bVar.A();
        z10 = true;
        if (measuredHeight < bVar.Y()) {
            measuredHeight = bVar.Y();
        } else if (measuredHeight > bVar.Z()) {
            measuredHeight = bVar.Z();
        } else {
            z11 = z10;
        }
        if (z11) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, C.BUFFER_FLAG_ENCRYPTED);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, C.BUFFER_FLAG_ENCRYPTED);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            v(i10, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.f52687a.g(view, i10);
        }
    }

    public final void d(int i10, List list) {
        int i11 = this.f52689c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.f52689c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.f52690d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }

    public final ArrayList f(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            Ud.b bVar = (Ud.b) this.f52687a.d(i11).getLayoutParams();
            b bVar2 = new b();
            bVar2.f52695b = bVar.getOrder();
            bVar2.f52694a = i11;
            arrayList.add(bVar2);
        }
        return arrayList;
    }

    public final void g(int i10, int i11, int i12) {
        int mode;
        int size;
        Ud.a aVar = this.f52687a;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(F9.c.a(flexDirection, "Invalid flex direction: "));
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        }
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f22633g = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent == 1) {
                    c cVar = new c();
                    cVar.f22633g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, cVar);
                    return;
                }
                if (alignContent == 2) {
                    aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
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
                            c cVar2 = new c();
                            if (i13 == flexLinesInternal.size() - 2) {
                                cVar2.f22633g = Math.round(f10 + size3);
                                f10 = 0.0f;
                            } else {
                                cVar2.f22633g = Math.round(size3);
                            }
                            int i14 = cVar2.f22633g;
                            float f11 = (size3 - i14) + f10;
                            if (f11 > 1.0f) {
                                cVar2.f22633g = i14 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                cVar2.f22633g = i14 - 1;
                                f11 += 1.0f;
                            }
                            f10 = f11;
                            arrayList.add(cVar2);
                        }
                        i13++;
                    }
                    aVar.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    c cVar3 = new c();
                    cVar3.f22633g = size5;
                    for (c cVar4 : flexLinesInternal) {
                        arrayList2.add(cVar3);
                        arrayList2.add(cVar4);
                        arrayList2.add(cVar3);
                    }
                    aVar.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i13 < size7) {
                        c cVar5 = flexLinesInternal.get(i13);
                        float f13 = cVar5.f22633g + size6;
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
                        cVar5.f22633g = iRound;
                        i13++;
                    }
                }
            }
        }
    }

    public final void h(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        a aVar;
        int i13;
        int i14;
        Ud.a aVar2 = this.f52687a;
        int flexItemCount = aVar2.getFlexItemCount();
        boolean[] zArr = this.f52688b;
        if (zArr == null) {
            this.f52688b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.f52688b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i12 >= aVar2.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar2.getFlexDirection();
        int flexDirection2 = aVar2.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = aVar2.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = aVar2.getPaddingLeft();
            paddingRight = aVar2.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(F9.c.a(flexDirection, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                size = aVar2.getLargestMainSize();
            }
            paddingLeft = aVar2.getPaddingTop();
            paddingRight = aVar2.getPaddingBottom();
        }
        int i15 = paddingRight + paddingLeft;
        int i16 = size;
        int[] iArr = this.f52689c;
        int i17 = iArr != null ? iArr[i12] : 0;
        List<c> flexLinesInternal = aVar2.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i17 < size2) {
            c cVar = flexLinesInternal.get(i17);
            int i18 = cVar.f22631e;
            if (i18 >= i16 || !cVar.f22642q) {
                aVar = this;
                i13 = i10;
                i14 = i11;
                if (i18 > i16 && cVar.f22643r) {
                    aVar.q(i13, i14, cVar, i16, i15, false);
                }
            } else {
                aVar = this;
                i13 = i10;
                i14 = i11;
                aVar.l(i13, i14, cVar, i16, i15, false);
            }
            i17++;
            this = aVar;
            i10 = i13;
            i11 = i14;
        }
    }

    public final void i(int i10) {
        int[] iArr = this.f52689c;
        if (iArr == null) {
            this.f52689c = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.f52689c = Arrays.copyOf(this.f52689c, Math.max(iArr.length * 2, i10));
        }
    }

    public final void j(int i10) {
        long[] jArr = this.f52690d;
        if (jArr == null) {
            this.f52690d = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f52690d = Arrays.copyOf(this.f52690d, Math.max(jArr.length * 2, i10));
        }
    }

    public final void k(int i10) {
        long[] jArr = this.f52691e;
        if (jArr == null) {
            this.f52691e = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f52691e = Arrays.copyOf(this.f52691e, Math.max(jArr.length * 2, i10));
        }
    }

    public final void l(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        int i14;
        float f10;
        float f11;
        int iMax;
        double d10;
        double d11;
        float f12 = cVar.f22636j;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i12 < (i14 = cVar.f22631e)) {
            return;
        }
        float f14 = (i12 - i14) / f12;
        cVar.f22631e = i13 + cVar.f22632f;
        if (!z10) {
            cVar.f22633g = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f15 = 0.0f;
        while (i15 < cVar.f22634h) {
            int i17 = cVar.f22640o + i15;
            Ud.a aVar = this.f52687a;
            View viewJ = aVar.j(i17);
            if (viewJ == null || viewJ.getVisibility() == 8) {
                f10 = f13;
                f11 = f14;
                z11 = z11;
            } else {
                Ud.b bVar = (Ud.b) viewJ.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                f10 = f13;
                if (flexDirection == 0 || flexDirection == 1) {
                    f11 = f14;
                    boolean z12 = z11;
                    int measuredWidth = viewJ.getMeasuredWidth();
                    long[] jArr = this.f52691e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i17];
                    }
                    int measuredHeight = viewJ.getMeasuredHeight();
                    long[] jArr2 = this.f52691e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i17] >> 32);
                    }
                    if (this.f52688b[i17] || bVar.E() <= f10) {
                        z11 = z12;
                    } else {
                        float fE = (bVar.E() * f11) + measuredWidth;
                        if (i15 == cVar.f22634h - 1) {
                            fE += f15;
                            f15 = f10;
                        }
                        int iRound = Math.round(fE);
                        if (iRound > bVar.N()) {
                            iRound = bVar.N();
                            this.f52688b[i17] = true;
                            cVar.f22636j -= bVar.E();
                            z11 = true;
                        } else {
                            float f16 = (fE - iRound) + f15;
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
                        int iM = m(i11, bVar, cVar.f22638m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, C.BUFFER_FLAG_ENCRYPTED);
                        viewJ.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewJ.getMeasuredWidth();
                        int measuredHeight2 = viewJ.getMeasuredHeight();
                        v(i17, iMakeMeasureSpec, iM, viewJ);
                        aVar.g(viewJ, i17);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, aVar.h(viewJ) + bVar.R() + bVar.B() + measuredHeight);
                    cVar.f22631e = bVar.W() + bVar.T() + measuredWidth + cVar.f22631e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewJ.getMeasuredHeight();
                    long[] jArr3 = this.f52691e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i17] >> 32);
                    }
                    int measuredWidth3 = viewJ.getMeasuredWidth();
                    long[] jArr4 = this.f52691e;
                    f11 = f14;
                    boolean z13 = z11;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i17];
                    }
                    if (this.f52688b[i17] || bVar.E() <= f10) {
                        z11 = z13;
                    } else {
                        float fE2 = (bVar.E() * f11) + measuredHeight3;
                        if (i15 == cVar.f22634h - 1) {
                            fE2 += f15;
                            f15 = f10;
                        }
                        int iRound2 = Math.round(fE2);
                        if (iRound2 > bVar.Z()) {
                            iRound2 = bVar.Z();
                            this.f52688b[i17] = true;
                            cVar.f22636j -= bVar.E();
                            z11 = true;
                        } else {
                            float f17 = (fE2 - iRound2) + f15;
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
                        int iN = n(i10, bVar, cVar.f22638m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, C.BUFFER_FLAG_ENCRYPTED);
                        viewJ.measure(iN, iMakeMeasureSpec2);
                        measuredWidth3 = viewJ.getMeasuredWidth();
                        int measuredHeight4 = viewJ.getMeasuredHeight();
                        v(i17, iN, iMakeMeasureSpec2, viewJ);
                        aVar.g(viewJ, i17);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, aVar.h(viewJ) + bVar.W() + bVar.T() + measuredWidth3);
                    cVar.f22631e = bVar.R() + bVar.B() + measuredHeight3 + cVar.f22631e;
                }
                cVar.f22633g = Math.max(cVar.f22633g, iMax);
                i16 = iMax;
            }
            i15++;
            f13 = f10;
            f14 = f11;
        }
        if (!z11 || i14 == cVar.f22631e) {
            return;
        }
        l(i10, i11, cVar, i12, i13, true);
    }

    public final int m(int i10, Ud.b bVar, int i11) {
        Ud.a aVar = this.f52687a;
        int iE = aVar.e(i10, bVar.R() + bVar.B() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i11, bVar.e());
        int size = View.MeasureSpec.getSize(iE);
        if (size > bVar.Z()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.Z(), View.MeasureSpec.getMode(iE));
        }
        return size < bVar.Y() ? View.MeasureSpec.makeMeasureSpec(bVar.Y(), View.MeasureSpec.getMode(iE)) : iE;
    }

    public final int n(int i10, Ud.b bVar, int i11) {
        Ud.a aVar = this.f52687a;
        int iC = aVar.c(i10, bVar.W() + bVar.T() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i11, bVar.g());
        int size = View.MeasureSpec.getSize(iC);
        if (size > bVar.N()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.N(), View.MeasureSpec.getMode(iC));
        }
        return size < bVar.A() ? View.MeasureSpec.makeMeasureSpec(bVar.A(), View.MeasureSpec.getMode(iC)) : iC;
    }

    public final void o(View view, c cVar, int i10, int i11, int i12, int i13) {
        Ud.b bVar = (Ud.b) view.getLayoutParams();
        Ud.a aVar = this.f52687a;
        int alignItems = aVar.getAlignItems();
        if (bVar.s() != -1) {
            alignItems = bVar.s();
        }
        int i14 = cVar.f22633g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (aVar.getFlexWrap() != 2) {
                    int i15 = i11 + i14;
                    view.layout(i10, (i15 - view.getMeasuredHeight()) - bVar.R(), i12, i15 - bVar.R());
                    return;
                }
                int measuredHeight = view.getMeasuredHeight();
                int iB = bVar.B() + measuredHeight + (i11 - i14);
                int measuredHeight2 = view.getMeasuredHeight();
                view.layout(i10, iB, i12, bVar.B() + measuredHeight2 + (i13 - i14));
                return;
            }
            if (alignItems == 2) {
                int iB2 = ((bVar.B() + (i14 - view.getMeasuredHeight())) - bVar.R()) / 2;
                if (aVar.getFlexWrap() != 2) {
                    int i16 = i11 + iB2;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                } else {
                    int i17 = i11 - iB2;
                    view.layout(i10, i17, i12, view.getMeasuredHeight() + i17);
                    return;
                }
            }
            if (alignItems == 3) {
                if (aVar.getFlexWrap() != 2) {
                    int iMax = Math.max(cVar.l - view.getBaseline(), bVar.B());
                    view.layout(i10, i11 + iMax, i12, i13 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (cVar.l - view.getMeasuredHeight()), bVar.R());
                    view.layout(i10, i11 - iMax2, i12, i13 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (aVar.getFlexWrap() != 2) {
            view.layout(i10, bVar.B() + i11, i12, bVar.B() + i13);
        } else {
            view.layout(i10, i11 - bVar.R(), i12, i13 - bVar.R());
        }
    }

    public final void p(View view, c cVar, boolean z10, int i10, int i11, int i12, int i13) {
        Ud.b bVar = (Ud.b) view.getLayoutParams();
        int alignItems = this.f52687a.getAlignItems();
        if (bVar.s() != -1) {
            alignItems = bVar.s();
        }
        int i14 = cVar.f22633g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z10) {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - bVar.W(), i11, ((i12 + i14) - view.getMeasuredWidth()) - bVar.W(), i13);
                    return;
                }
                int measuredWidth = view.getMeasuredWidth();
                view.layout(bVar.T() + measuredWidth + (i10 - i14), i11, bVar.T() + view.getMeasuredWidth() + (i12 - i14), i13);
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
            view.layout(i10 - bVar.W(), i11, i12 - bVar.W(), i13);
        } else {
            view.layout(bVar.T() + i10, i11, bVar.T() + i12, i13);
        }
    }

    public final void q(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        float f10;
        int iMax;
        int i14 = cVar.f22631e;
        float f11 = cVar.f22637k;
        float f12 = 0.0f;
        if (f11 <= 0.0f || i12 > i14) {
            return;
        }
        float f13 = (i14 - i12) / f11;
        cVar.f22631e = i13 + cVar.f22632f;
        if (!z10) {
            cVar.f22633g = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f14 = 0.0f;
        while (i15 < cVar.f22634h) {
            int i17 = cVar.f22640o + i15;
            Ud.a aVar = this.f52687a;
            View viewJ = aVar.j(i17);
            if (viewJ == null || viewJ.getVisibility() == 8) {
                f10 = f12;
            } else {
                Ud.b bVar = (Ud.b) viewJ.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                f10 = f12;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewJ.getMeasuredWidth();
                    long[] jArr = this.f52691e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i17];
                    }
                    int measuredHeight = viewJ.getMeasuredHeight();
                    long[] jArr2 = this.f52691e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i17] >> 32);
                    }
                    if (!this.f52688b[i17] && bVar.y() > f10) {
                        float fY = measuredWidth - (bVar.y() * f13);
                        if (i15 == cVar.f22634h - 1) {
                            fY += f14;
                            f14 = f10;
                        }
                        int iRound = Math.round(fY);
                        if (iRound < bVar.A()) {
                            iRound = bVar.A();
                            this.f52688b[i17] = true;
                            cVar.f22637k -= bVar.y();
                            z11 = true;
                        } else {
                            float f15 = (fY - iRound) + f14;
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
                        int iM = m(i11, bVar, cVar.f22638m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, C.BUFFER_FLAG_ENCRYPTED);
                        viewJ.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewJ.getMeasuredWidth();
                        int measuredHeight2 = viewJ.getMeasuredHeight();
                        v(i17, iMakeMeasureSpec, iM, viewJ);
                        aVar.g(viewJ, i17);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, aVar.h(viewJ) + bVar.R() + bVar.B() + measuredHeight);
                    cVar.f22631e = bVar.W() + bVar.T() + measuredWidth + cVar.f22631e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewJ.getMeasuredHeight();
                    long[] jArr3 = this.f52691e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i17] >> 32);
                    }
                    int measuredWidth3 = viewJ.getMeasuredWidth();
                    long[] jArr4 = this.f52691e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i17];
                    }
                    if (!this.f52688b[i17] && bVar.y() > f10) {
                        float fY2 = measuredHeight3 - (bVar.y() * f13);
                        if (i15 == cVar.f22634h - 1) {
                            fY2 += f14;
                            f14 = f10;
                        }
                        int iRound2 = Math.round(fY2);
                        if (iRound2 < bVar.Y()) {
                            iRound2 = bVar.Y();
                            this.f52688b[i17] = true;
                            cVar.f22637k -= bVar.y();
                            z11 = true;
                        } else {
                            float f16 = (fY2 - iRound2) + f14;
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
                        int iN = n(i10, bVar, cVar.f22638m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, C.BUFFER_FLAG_ENCRYPTED);
                        viewJ.measure(iN, iMakeMeasureSpec2);
                        measuredWidth3 = viewJ.getMeasuredWidth();
                        int measuredHeight4 = viewJ.getMeasuredHeight();
                        v(i17, iN, iMakeMeasureSpec2, viewJ);
                        aVar.g(viewJ, i17);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, aVar.h(viewJ) + bVar.W() + bVar.T() + measuredWidth3);
                    cVar.f22631e = bVar.R() + bVar.B() + measuredHeight3 + cVar.f22631e;
                }
                cVar.f22633g = Math.max(cVar.f22633g, iMax);
                i16 = iMax;
            }
            i15++;
            f12 = f10;
        }
        if (!z11 || i14 == cVar.f22631e) {
            return;
        }
        q(i10, i11, cVar, i12, i13, true);
    }

    public final void s(View view, int i10, int i11) {
        Ud.b bVar = (Ud.b) view.getLayoutParams();
        int iT = (i10 - bVar.T()) - bVar.W();
        Ud.a aVar = this.f52687a;
        int iMin = Math.min(Math.max(iT - aVar.h(view), bVar.A()), bVar.N());
        long[] jArr = this.f52691e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i11] >> 32) : view.getMeasuredHeight(), C.BUFFER_FLAG_ENCRYPTED);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, C.BUFFER_FLAG_ENCRYPTED);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        v(i11, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        aVar.g(view, i11);
    }

    public final void t(View view, int i10, int i11) {
        Ud.b bVar = (Ud.b) view.getLayoutParams();
        int iB = (i10 - bVar.B()) - bVar.R();
        Ud.a aVar = this.f52687a;
        int iMin = Math.min(Math.max(iB - aVar.h(view), bVar.Y()), bVar.Z());
        long[] jArr = this.f52691e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i11] : view.getMeasuredWidth(), C.BUFFER_FLAG_ENCRYPTED);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, C.BUFFER_FLAG_ENCRYPTED);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        v(i11, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        aVar.g(view, i11);
    }

    public final void u(int i10) {
        View viewJ;
        Ud.a aVar = this.f52687a;
        if (i10 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        if (aVar.getAlignItems() != 4) {
            for (c cVar : aVar.getFlexLinesInternal()) {
                for (Integer num : cVar.f22639n) {
                    View viewJ2 = aVar.j(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(viewJ2, cVar.f22633g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(F9.c.a(flexDirection, "Invalid flex direction: "));
                        }
                        s(viewJ2, cVar.f22633g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f52689c;
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
            c cVar2 = flexLinesInternal.get(i11);
            int i12 = cVar2.f22634h;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = cVar2.f22640o + i13;
                if (i13 < aVar.getFlexItemCount() && (viewJ = aVar.j(i14)) != null && viewJ.getVisibility() != 8) {
                    Ud.b bVar = (Ud.b) viewJ.getLayoutParams();
                    if (bVar.s() == -1 || bVar.s() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(viewJ, cVar2.f22633g, i14);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException(F9.c.a(flexDirection, "Invalid flex direction: "));
                            }
                            s(viewJ, cVar2.f22633g, i14);
                        }
                    }
                }
            }
        }
    }

    public final void v(int i10, int i11, int i12, View view) {
        long[] jArr = this.f52690d;
        if (jArr != null) {
            jArr[i10] = (((long) i11) & 4294967295L) | (((long) i12) << 32);
        }
        long[] jArr2 = this.f52691e;
        if (jArr2 != null) {
            jArr2[i10] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & 4294967295L);
        }
    }
}
