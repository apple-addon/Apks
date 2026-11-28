package com.apple.android.music.collection2.viewmodel;

import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000Ü\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010#\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0083\u0003*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0084\u0003\u0085\u0003B3\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010\"J\r\u0010+\u001a\u00020\u0013¢\u0006\u0004\b+\u0010\"J\u0015\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u001e¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J#\u00106\u001a\u00020\u00132\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001e\u0018\u000103¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u001e¢\u0006\u0004\b9\u0010.J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010;\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u0010\"J\u000f\u0010C\u001a\u00020\u0013H\u0016¢\u0006\u0004\bC\u0010\"J\u0012\u0010E\u001a\u0004\u0018\u00010DH\u0096@¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0014¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010J\u001a\u00028\u0000H\u0014¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000MH$¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\bU\u0010VJ'\u0010Y\u001a\u00020\u00192\u0006\u0010P\u001a\u00028\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010WH$¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\b]\u0010^J%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010P\u001a\u0004\u0018\u00010\u0001H$¢\u0006\u0004\b\u001a\u0010_J\u0017\u0010`\u001a\u00020\u001e2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bb\u0010\u0017J\r\u0010c\u001a\u00020\u0013¢\u0006\u0004\bc\u0010\"J\u0019\u0010f\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0013¢\u0006\u0004\bh\u0010\"J\r\u0010i\u001a\u00020\u0013¢\u0006\u0004\bi\u0010\"J\u000f\u0010j\u001a\u00020\u0013H\u0016¢\u0006\u0004\bj\u0010\"J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010.J\u000f\u0010l\u001a\u00020\u0013H\u0016¢\u0006\u0004\bl\u0010\"J'\u0010p\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u00192\u0006\u0010o\u001a\u00020\u001eH\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0013H\u0014¢\u0006\u0004\bt\u0010\"J\u000f\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u0019\u0010y\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0004\by\u0010zJ\u001b\u0010|\u001a\u0004\u0018\u00010\u00012\b\u0010{\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b|\u0010}J\"\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010~2\b\u0010{\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J&\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010[2\u000e\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010[¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u008a\u0001\u001a\u00030\u0089\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u001eH\u0004¢\u0006\u0005\b\u008c\u0001\u0010 J#\u0010\u008d\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008d\u0001\u0010sJ#\u0010\u008e\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008e\u0001\u0010sJ#\u0010\u008f\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008f\u0001\u0010sJ\u001c\u0010\u0091\u0001\u001a\u00020\u001e2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0091\u0001\u0010aJ\u0013\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0017J\u001b\u0010\u0093\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0093\u0001\u0010LJ\u001c\u0010\u0096\u0001\u001a\u00020\u00132\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\"J\u0015\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0014\u0010\u009c\u0001\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u009f\u0001\u0010&J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010¢\u0001J\u001c\u0010¥\u0001\u001a\u00020\u00132\b\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b§\u0001\u0010\"J\u001a\u0010©\u0001\u001a\u00020\u00132\u0007\u0010¨\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b©\u0001\u0010.J\u001b\u0010«\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010[H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0011\u0010¯\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b¯\u0001\u0010 J\u0011\u0010°\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b°\u0001\u0010\"J\u000f\u0010±\u0001\u001a\u00020\u0013¢\u0006\u0005\b±\u0001\u0010\"J\u0011\u0010²\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b²\u0001\u0010\"J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b³\u0001\u0010\"J\u0011\u0010´\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b´\u0001\u0010\"J\u0011\u0010µ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bµ\u0001\u0010\"J\u0011\u0010¶\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¶\u0001\u0010\"J\u0011\u0010·\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b·\u0001\u0010\"J6\u0010¼\u0001\u001a\u00030»\u00012\u0006\u0010P\u001a\u00020\u00012\u0007\u0010¸\u0001\u001a\u00020\u001e2\u0007\u0010¹\u0001\u001a\u00020\u001e2\u0007\u0010º\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J2\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010~2\r\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020\\0[2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001c\u0010Ã\u0001\u001a\u00020\u001e2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0002¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001d\u0010Ç\u0001\u001a\u00030\u0089\u00012\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001R)\u0010{\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b{\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R,\u0010Î\u0001\u001a\u0005\u0018\u00010 \u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R+\u0010Ô\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010É\u0001\u001a\u0006\bÕ\u0001\u0010Ë\u0001\"\u0006\bÖ\u0001\u0010Í\u0001R+\u0010×\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010É\u0001\u001a\u0006\bØ\u0001\u0010Ë\u0001\"\u0006\bÙ\u0001\u0010Í\u0001R&\u0010\u001c\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010Ú\u0001\u001a\u0005\bÛ\u0001\u0010\u001d\"\u0006\bÜ\u0001\u0010Ý\u0001R'\u0010Þ\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0005\bà\u0001\u0010 \"\u0005\bá\u0001\u0010.R#\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020#0â\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R'\u0010ç\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bç\u0001\u0010ß\u0001\u001a\u0005\bç\u0001\u0010 \"\u0005\bè\u0001\u0010.R+\u0010é\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010É\u0001\u001a\u0006\bê\u0001\u0010Ë\u0001\"\u0006\bë\u0001\u0010Í\u0001R'\u0010ì\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bì\u0001\u0010ß\u0001\u001a\u0005\bì\u0001\u0010 \"\u0005\bí\u0001\u0010.R'\u0010î\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bî\u0001\u0010ß\u0001\u001a\u0005\bï\u0001\u0010 \"\u0005\bð\u0001\u0010.R*\u0010ñ\u0001\u001a\u0004\u0018\u00010'8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0005\bó\u0001\u0010)\"\u0006\bô\u0001\u0010õ\u0001R(\u0010ö\u0001\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bö\u0001\u0010Ú\u0001\u001a\u0005\b÷\u0001\u0010\u001d\"\u0006\bø\u0001\u0010Ý\u0001R'\u0010ù\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bù\u0001\u0010ß\u0001\u001a\u0005\bù\u0001\u0010 \"\u0005\bú\u0001\u0010.R'\u0010û\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bû\u0001\u0010ß\u0001\u001a\u0005\bû\u0001\u0010 \"\u0005\bü\u0001\u0010.R4\u0010þ\u0001\u001a\u0004\u0018\u00018\u00002\t\u0010ý\u0001\u001a\u0004\u0018\u00018\u00008\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0005\b\u0080\u0002\u0010\u0017\"\u0005\b\u0081\u0002\u0010LR+\u0010\u0082\u0002\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010É\u0001\u001a\u0006\b\u0083\u0002\u0010Ë\u0001\"\u0006\b\u0084\u0002\u0010Í\u0001R&\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u0085\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001e\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R#\u0010\u008e\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0006¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u008e\u0002\u0010\u0090\u0002R \u0010\u0092\u0002\u001a\u00030\u0091\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0018\u0010\u0097\u0002\u001a\u00030\u0096\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0018\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001d\u0010 \u0002\u001a\u00030\u009f\u00028\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002R\u0018\u0010¥\u0002\u001a\u00030¤\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001d\u0010¨\u0002\u001a\u00030§\u00028\u0006¢\u0006\u0010\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002R$\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030£\u00010¬\u00028\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002R\u001e\u0010±\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010®\u0002R\u001f\u0010³\u0002\u001a\n\u0012\u0005\u0012\u00030²\u00020¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010®\u0002R$\u0010´\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010®\u0002R+\u0010\u009c\u0001\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010\u009d\u0001\"\u0006\b·\u0002\u0010¸\u0002R \u0010¹\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010\u008c\u0002R%\u0010º\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008d\u00028\u0006¢\u0006\u0010\n\u0006\bº\u0002\u0010\u008f\u0002\u001a\u0006\b»\u0002\u0010\u0090\u0002R*\u0010À\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¼\u00020\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010\u0090\u0002R$\u0010Â\u0002\u001a\n\u0012\u0005\u0012\u00030Á\u00020\u008d\u00028\u0006¢\u0006\u0010\n\u0006\bÂ\u0002\u0010\u008f\u0002\u001a\u0006\bÃ\u0002\u0010\u0090\u0002R\u001e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u008f\u0002R\u0017\u00108\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010ß\u0001R'\u0010Ç\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0002\u0010¾\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002R%\u0010,\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÈ\u0002\u0010¾\u0002\u001a\u0005\b,\u0010\u0090\u0002R)\u0010É\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÉ\u0002\u0010ÿ\u0001\u001a\u0005\bÊ\u0002\u0010\u0017\"\u0005\bË\u0002\u0010LR?\u0010Í\u0002\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00190â\u0001\u0018\u00010Ì\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0002\u0010Î\u0002\u001a\u0006\bÏ\u0002\u0010Ð\u0002\"\u0006\bÑ\u0002\u0010Ò\u0002R9\u0010Õ\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0\u00180M8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÓ\u0002\u0010¾\u0002\u001a\u0005\bÔ\u0002\u0010OR)\u0010Ø\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0002\u0010¾\u0002\u001a\u0006\b×\u0002\u0010Æ\u0002R)\u0010Û\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0002\u0010¾\u0002\u001a\u0006\bÚ\u0002\u0010\u0090\u0002R(\u0010Þ\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÜ\u0002\u0010¾\u0002\u001a\u0006\bÝ\u0002\u0010Æ\u0002R(\u0010à\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0002\u0010¾\u0002\u001a\u0006\b\u008a\u0001\u0010\u0090\u0002R-\u0010ã\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[0\u008d\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0002\u0010¾\u0002\u001a\u0006\bâ\u0002\u0010\u0090\u0002R/\u0010ê\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030æ\u00020å\u00020ä\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bç\u0002\u0010¾\u0002\u001a\u0006\bè\u0002\u0010é\u0002R\u001c\u0010ì\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u001c\u0010î\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010í\u0002R\u0018\u0010ð\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u001a\u0010ô\u0002\u001a\u0005\u0018\u00010»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bò\u0002\u0010ó\u0002R)\u0010÷\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0005\u0012\u00030õ\u00020Ì\u00020\u008d\u00028F¢\u0006\b\u001a\u0006\bö\u0002\u0010\u0090\u0002R\u001c\u0010ú\u0002\u001a\n\u0012\u0005\u0012\u00030ø\u00020\u008d\u00028F¢\u0006\b\u001a\u0006\bù\u0002\u0010\u0090\u0002R\u0018\u0010ü\u0002\u001a\u00030»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010ó\u0002R\u001f\u0010þ\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0M8F¢\u0006\u0007\u001a\u0005\bý\u0002\u0010OR \u0010\u0082\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0ÿ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003¨\u0006\u0086\u0003"}, d2 = {"Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "T", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "LF7/q;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "response", "", "recordPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "currentContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/Pair;", "", "getLibraryItemCounts", "()Lkotlin/Pair;", "launchMode", "()I", "", "hasNetworkConnection", "()Z", "reloadData", "()V", "", "trackId", "isTrackBlockedOffline", "(Ljava/lang/String;)Z", "LF9/a;", "buildPlayFilter", "()LF9/a;", "playInAddMusicMode", "clearUpsellBanner", "isAddMusicMode", "setAddMusicMode", "(Z)V", "LD7/d;", "action", "dispatchContainer", "(LD7/d;)Z", "LDh/b;", "Lt8/c;", "registerCallback", "reRegisterDownloadListener", "(LDh/b;)V", "isTablet", "onTabletChanged", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "onContainerRemovedFromLibrary", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "onTracksRemovedFromLibrary", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onTracksOfflineRemoved", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "onContainerOfflineRemoved", "onContainerDownloadsSettled", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "fetchLibraryAttributesFromSource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "buildResyncQueryCmd", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "fresh", "reconcileFromResync", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/H;", "loadDataFromRepo", "()Landroidx/lifecycle/H;", "entity", "LB7/d;", "transformToHeaderMetadata", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;", "LA7/a;", "transformToFooter", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;", "", "entityTracks", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "LD7/h;", "transformToTrackList", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;", "hasPlayableTracks", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "peekAutoPlay", "consumeAutoPlay", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "startLibraryStateMachine", "onNetworkConnectionChanged", "refreshData", "forceCatalogQuery", "refreshState", "item", "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onPageDataSourceInitiated", "Ls7/a;", "getAppBarLayoutStyle", "()Ls7/a;", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "LD7/s;", "rowId", "trackPositionOf", "(LD7/s;)Ljava/lang/Integer;", "rowIds", "tracksOfGroup", "(Ljava/util/List;)Ljava/util/List;", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "hasValidData", "updateItemInViewModelWhenRemovedFromLibrary", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "newItem", "updateItemInViewModel", "getPreviewPlaybackItem", "updatePreviewPlaybackItem", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "collectionId", "isCurrentCollection", "", "collectionPid", "(J)Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "invalidateOptionsMenu", "offlineBannerVisible", "setOfflineBannerVisible", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "getSearchResultItems", "()Ljava/util/List;", "isUserCreatedPlaylist", "reloadFromCloudServiceEvent", "onUpsellBannerClick", "publishContainerState", "publishHeader", "refreshHeaderAndArtwork", "resolveLibraryArtworkIfNeeded", "publishFooter", "publishActionButton", "isUberHeader", "motionEnabled", "isConnected", "Lm7/f;", "computeColorScheme", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZZ)Lm7/f;", "rows", "Lcom/apple/android/music/player/a;", "playbackState", "findMatchingRowIds", "(Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;", "isPlayingFromThisCollection", "(Lcom/apple/android/music/player/a;)Z", "LB7/h;", "state", "actionButtonFor", "(LB7/h;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "persistentId", "Ljava/lang/Long;", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "url", "getUrl", "setUrl", "I", "getLaunchMode", "setLaunchMode", "(I)V", "forceCacheReload", "Z", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "filterByEntity", "LF9/a;", "getFilterByEntity", "setFilterByEntity", "(LF9/a;)V", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "isContainerSelected", "setContainerSelected", "isAutomaticPlay", "setAutomaticPlay", "container", "data", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "setData", "recommendationId", "getRecommendationId", "setRecommendationId", "LF7/J;", "autoPlay", "LF7/J;", "getAutoPlay", "()LF7/J;", "LQj/j0;", "_isPageSettled", "LQj/j0;", "LQj/x0;", "isPageSettled", "LQj/x0;", "()LQj/x0;", "LE7/i;", "playbackHelper", "LE7/i;", "getPlaybackHelper", "()LE7/i;", "LE7/g;", "libraryHelper", "LE7/g;", "LE7/c;", "artworkResolver", "LE7/c;", "LE7/f;", "colorSchemeHelper", "LE7/f;", "Lk7/d;", "classicalHelper", "Lk7/d;", "getClassicalHelper", "()Lk7/d;", "LF7/x;", "libraryStateMachine", "LF7/x;", "LB7/e;", "headerState", "LB7/e;", "getHeaderState", "()LB7/e;", "Landroidx/lifecycle/MutableLiveData;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "offlineBannerVisibleLiveData", "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;", "loadTrigger", "selectedItemStateLiveData", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "getMetricsPageRenderEvent", "setMetricsPageRenderEvent", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "_upsellBannerTitle", "upsellBannerTitle", "getUpsellBannerTitle", "LD7/e;", "nowPlaying$delegate", "Lai/k;", "getNowPlaying", "nowPlaying", "LD7/f;", "queueCapabilityState", "getQueueCapabilityState", "_isAddMusicMode$delegate", "get_isAddMusicMode", "()LQj/j0;", "_isAddMusicMode", "isAddMusicMode$delegate", "itemPreviewed", "getItemPreviewed", "setItemPreviewed", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "result$delegate", "getResult", "result", "_footerData$delegate", "get_footerData", "_footerData", "footerData$delegate", "getFooterData", "footerData", "_actionButtonState$delegate", "get_actionButtonState", "_actionButtonState", "actionButtonState$delegate", "actionButtonState", "trackDisplayItems$delegate", "getTrackDisplayItems", "trackDisplayItems", "LQj/g;", "Landroidx/paging/W;", "LD7/p;", "trackListFlow$delegate", "getTrackListFlow", "()LQj/g;", "trackListFlow", "LNj/r0;", "cloudResyncJob", "LNj/r0;", "libraryArtworkJob", "LNj/D;", "coroutineExceptionHandler", "LNj/D;", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "LD7/u;", "getTrackStates", "trackStates", "LB7/i;", "getContainerState", "containerState", "getColorScheme", "colorScheme", "getSelectedTrackIds", "selectedTrackIds", "LQj/n0;", "getContainerLibraryAttributes", "()LQj/n0;", "containerLibraryAttributes", "Companion", "g", "f", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> extends com.apple.android.music.common.BaseViewModel implements com.apple.android.music.collection.mediaapi.viewmodel.g, F7.q {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.f Companion = null;
    private static final java.lang.String TAG = "BaseCollectionViewModel";
    private final p020ai.k _actionButtonState$delegate;
    private final p020ai.k _footerData$delegate;
    private final p020ai.k _isAddMusicMode$delegate;
    private final Qj.j0<java.lang.Boolean> _isPageSettled;
    private final Qj.j0<java.lang.String> _upsellBannerTitle;
    private final p020ai.k actionButtonState$delegate;
    private final E7.c artworkResolver;
    private final F7.J<kotlin.Unit> autoPlay;
    private final p220k7.d classicalHelper;
    private java.lang.String cloudId;
    private Nj.InterfaceC1721r0 cloudResyncJob;
    private final E7.f colorSchemeHelper;
    private final Nj.D coroutineExceptionHandler;
    private T data;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> errorLiveData;
    private F9.a filterByEntity;
    private int filteredOutItemCount;
    private final p020ai.k footerData$delegate;
    private boolean forceCacheReload;
    private final B7.e headerState;
    private java.lang.String highlightedTrackId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f39845id;
    private java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> idsToIndex;
    private final p020ai.k isAddMusicMode$delegate;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private final Qj.x0<java.lang.Boolean> isPageSettled;
    private boolean isPlayableOnLoad;
    private boolean isShowOfflineContentOnly;
    private boolean isTablet;
    private com.apple.android.music.mediaapi.models.MediaEntity itemPreviewed;
    private int launchMode;
    private Nj.InterfaceC1721r0 libraryArtworkJob;
    private final E7.g libraryHelper;
    private final F7.x libraryStateMachine;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g> loadTrigger;
    private com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent;
    private final Qj.x0<java.lang.Boolean> motionEnabled;
    private final p020ai.k nowPlaying$delegate;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> offlineBannerVisibleLiveData;
    private java.lang.Long persistentId;
    private final E7.i playbackHelper;
    private final Qj.x0<D7.f> queueCapabilityState;
    private java.lang.String recommendationId;
    private final p020ai.k result$delegate;
    private final java.util.Set<java.lang.String> selectedItemIds;
    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> selectedItemStateLiveData;
    private boolean shouldSyncPlaylistToCloud;
    private final p020ai.k trackDisplayItems$delegate;
    private final p020ai.k trackListFlow$delegate;
    private final Qj.x0<java.lang.String> upsellBannerTitle;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1", f = "BaseCollectionViewModel.kt", l = {361}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39847b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0469a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39848a;

            public C0469a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39848a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r0 = r0.f39848a
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$publishFooter(r0)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$publishActionButton(r0)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<B7.i> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.x0 f39849a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0470a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f39850a;

                /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "BaseCollectionViewModel.kt", l = {50}, m = "emit")
                public static final class C0471a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f39851a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f39852b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.a.b.C0470a f39853c;

                    public C0471a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.a.b.C0470a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f39853c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f39851a = r2
                            int r2 = r1.f39852b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f39852b = r2
                            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a r2 = r1.f39853c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0470a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f39850a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.a.b.C0470a.C0471a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a$a r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.a.b.C0470a.C0471a) r0
                        int r1 = r0.f39852b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f39852b = r1
                        goto L18
                    L13:
                        com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f39851a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f39852b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L4a
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        B7.i r6 = (B7.i) r6
                        B7.g r6 = r6.f959a
                        B7.g$e r2 = B7.g.e.f953a
                        boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
                        if (r6 != 0) goto L4a
                        r0.f39852b = r3
                        Qj.h r4 = r4.f39850a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.x0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39849a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super B7.i> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a
                    r0.<init>(r2)
                    Qj.x0 r1 = r1.f39849a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.a> r2) {
                r0 = this;
                r0.f39847b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f39847b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r7.f39846a
                if (r2 == 0) goto L15
                if (r2 != r0) goto Ld
                p020ai.r.b(r8)
                goto L4d
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r8 = r7.f39847b
                Qj.x0 r2 = r8.getContainerState()
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b r3 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b
                r3.<init>(r2)
                Qj.n0 r2 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getContainerLibraryAttributes(r8)
                r4 = 2
                Qj.g[] r4 = new Qj.InterfaceC1832g[r4]
                r5 = 0
                r4[r5] = r3
                r4[r0] = r2
                int r2 = Qj.O.f16010a
                java.lang.Iterable r2 = p042bi.n.K(r4)
                Rj.l r3 = new Rj.l
                ei.f r4 = p108ei.f.f57341a
                Pj.a r5 = Pj.a.SUSPEND
                r6 = -2
                r3.<init>(r2, r4, r6, r5)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$a r2 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$a
                r2.<init>(r8)
                r7.f39846a = r0
                java.lang.Object r7 = r3.collect(r2, r7)
                if (r7 != r1) goto L4d
                return r1
            L4d:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$2", f = "BaseCollectionViewModel.kt", l = {369}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39855b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39856a;

            public a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39856a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r0 = r0.f39856a
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$refreshHeaderAndArtwork(r0)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.b> r2) {
                r0 = this;
                r0.f39855b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f39855b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39854a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L39
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                ja.u0 r5 = p202ja.C5143u0.f60961a
                r5.getClass()
                Qj.b0 r5 = p202ja.C5143u0.l()
                Qj.D r5 = com.apple.android.music.library3.Q0.p(r5, r2)
                Qj.g r5 = com.apple.android.music.library3.Q0.o(r5)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b$a r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b$a
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.f39855b
                r1.<init>(r3)
                r4.f39854a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$3", f = "BaseCollectionViewModel.kt", l = {374}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39858b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39859a;

            public a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39859a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    r11 = this;
                    r13 = 0
                    P9.d r12 = (P9.d) r12
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r11 = r11.f39859a
                    F7.x r2 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getLibraryStateMachine$p(r11)
                    r2.getClass()
                    java.lang.String r11 = "event"
                    kotlin.jvm.internal.l.g(r12, r11)
                    java.lang.Object r11 = r12.f15331b
                    boolean r0 = r11 instanceof E9.b
                    r6 = 0
                    if (r0 == 0) goto L1b
                    E9.b r11 = (E9.b) r11
                    goto L1c
                L1b:
                    r11 = r6
                L1c:
                    if (r11 != 0) goto L20
                    goto L391
                L20:
                    java.lang.String r0 = r11.f3287a
                    long r3 = r11.f3288b
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1 = r2.f4027b
                    boolean r5 = r1.isCurrentCollection(r0)
                    if (r5 != 0) goto L3d
                    boolean r1 = r1.isCurrentCollection(r3)
                    if (r1 == 0) goto L33
                    goto L3d
                L33:
                    if (r0 == 0) goto L3b
                    F7.I$b r1 = new F7.I$b
                    r1.<init>(r0)
                    goto L3f
                L3b:
                    r1 = r6
                    goto L3f
                L3d:
                    F7.I$a r1 = F7.I.a.f3983a
                L3f:
                    if (r1 != 0) goto L43
                    goto L391
                L43:
                    r1.toString()
                    int r12 = r12.f15330a
                    r0 = 27
                    r7 = 3
                    if (r12 == r0) goto L32d
                    r0 = 29
                    if (r12 == r0) goto L27d
                    r0 = 41
                    if (r12 == r0) goto L23a
                    r0 = 76
                    if (r12 == r0) goto L212
                    r0 = 81
                    if (r12 == r0) goto L1dd
                    r0 = 43
                    if (r12 == r0) goto L1ce
                    r0 = 44
                    if (r12 == r0) goto L100
                    switch(r12) {
                        case 37: goto Lc6;
                        case 38: goto La4;
                        case 39: goto L6a;
                        default: goto L68;
                    }
                L68:
                    goto L391
                L6a:
                    java.util.Objects.toString(r1)
                    D7.d$d r11 = D7.d.C0028d.f2684a
                    F7.I$a r12 = F7.I.a.f3983a
                    boolean r12 = r1.equals(r12)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r13 = r2.f4027b
                    if (r12 == 0) goto L86
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    r2.g(r11)
                    r2.e()
                    r13.reloadData()
                    goto L391
                L86:
                    boolean r11 = r1 instanceof F7.I.b
                    if (r11 == 0) goto L9e
                    F7.I$b r1 = (F7.I.b) r1
                    java.lang.String r11 = r1.f3984a
                    java.util.Set r12 = r13.getItemIndexesById(r11)
                    if (r12 != 0) goto L96
                    goto L391
                L96:
                    r2.d(r11)
                    r2.e()
                    goto L391
                L9e:
                    ai.n r11 = new ai.n
                    r11.<init>()
                    throw r11
                La4:
                    F7.I$a r11 = F7.I.a.f3983a
                    boolean r11 = r1.equals(r11)
                    if (r11 == 0) goto L391
                    B7.g$a r11 = B7.g.a.f949a
                    r2.h(r11)
                    E7.s r11 = E7.s.f3251a
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r12 = r2.f4027b
                    com.apple.android.music.mediaapi.models.MediaEntity r12 = r12.currentContainer()
                    t8.d r13 = p398t8.d.COMPLETE
                    r11.getClass()
                    E7.s.b(r12, r13)
                    r2.e()
                    goto L391
                Lc6:
                    java.util.Objects.toString(r1)
                    D7.d$c r11 = D7.d.c.f2683a
                    F7.I$a r12 = F7.I.a.f3983a
                    boolean r12 = r1.equals(r12)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r13 = r2.f4027b
                    if (r12 == 0) goto Le2
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    r2.g(r11)
                    r2.e()
                    r13.reloadData()
                    goto L391
                Le2:
                    boolean r11 = r1 instanceof F7.I.b
                    if (r11 == 0) goto Lfa
                    F7.I$b r1 = (F7.I.b) r1
                    java.lang.String r11 = r1.f3984a
                    java.util.Set r12 = r13.getItemIndexesById(r11)
                    if (r12 != 0) goto Lf2
                    goto L391
                Lf2:
                    r2.d(r11)
                    r2.e()
                    goto L391
                Lfa:
                    ai.n r11 = new ai.n
                    r11.<init>()
                    throw r11
                L100:
                    boolean r12 = r11 instanceof com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
                    if (r12 == 0) goto L107
                    com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r11 = (com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent) r11
                    goto L108
                L107:
                    r11 = r6
                L108:
                    if (r11 == 0) goto L391
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r12 = r2.f4027b
                    com.apple.android.music.mediaapi.models.MediaEntity r0 = r12.currentContainer()
                    F7.I$a r3 = F7.I.a.f3983a
                    boolean r3 = r1.equals(r3)
                    if (r3 == 0) goto L13a
                    B7.g$d r11 = B7.g.d.f952a
                    r2.h(r11)
                    D7.d$c r11 = D7.d.c.f2683a
                    r2.g(r11)
                    E7.s r11 = E7.s.f3251a
                    t8.d r13 = p398t8.d.CANCEL
                    r11.getClass()
                    E7.s.b(r0, r13)
                    E7.s.a(r0, r13)
                    r2.k()
                    r2.e()
                    r12.onContainerOfflineRemoved()
                    goto L391
                L13a:
                    boolean r3 = r1 instanceof F7.I.b
                    if (r3 == 0) goto L141
                    r6 = r1
                    F7.I$b r6 = (F7.I.b) r6
                L141:
                    if (r6 == 0) goto L391
                    java.lang.String r1 = r6.f3984a
                    if (r1 != 0) goto L149
                    goto L391
                L149:
                    java.util.Set r3 = r12.getItemIndexesById(r1)
                    if (r3 != 0) goto L151
                    goto L391
                L151:
                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                    java.util.Iterator r3 = r3.iterator()
                L157:
                    boolean r4 = r3.hasNext()
                    if (r4 == 0) goto L1aa
                    java.lang.Object r4 = r3.next()
                    java.lang.Number r4 = (java.lang.Number) r4
                    int r4 = r4.intValue()
                    com.apple.android.music.mediaapi.models.MediaEntity r4 = r12.getItemAtPos(r4)
                    if (r4 == 0) goto L157
                    E7.s r5 = E7.s.f3251a
                    r5.getClass()
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r4.getLibraryAttributes()
                    if (r5 == 0) goto L17b
                    r5.setDownloaded(r13)
                L17b:
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
                    r5 = 1
                    if (r4 == 0) goto L185
                    r4.setActionButtonState(r5)
                L185:
                    if (r0 == 0) goto L190
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r0.getLibraryAttributes()
                    if (r4 == 0) goto L190
                    r4.setDownloaded(r13)
                L190:
                    if (r0 == 0) goto L157
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r0.getLibraryAttributes()
                    if (r4 == 0) goto L157
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r0.getLibraryAttributes()
                    if (r6 == 0) goto L1a5
                    boolean r6 = r6.getInMyLibrary()
                    if (r6 != r5) goto L1a5
                    goto L1a6
                L1a5:
                    r5 = r13
                L1a6:
                    r4.setActionButtonState(r5)
                    goto L157
                L1aa:
                    Qj.l0 r13 = r2.f4034i
                    Qj.j0 r13 = r13.f16135a
                    java.lang.Object r13 = r13.getValue()
                    B7.i r13 = (B7.i) r13
                    B7.g r13 = r13.f959a
                    B7.g$a r0 = B7.g.a.f949a
                    boolean r13 = kotlin.jvm.internal.l.c(r13, r0)
                    if (r13 == 0) goto L1c3
                    B7.g$d r13 = B7.g.d.f952a
                    r2.h(r13)
                L1c3:
                    r2.d(r1)
                    r2.e()
                    r12.onTracksOfflineRemoved(r11)
                    goto L391
                L1ce:
                    F7.I$a r11 = F7.I.a.f3983a
                    boolean r11 = r1.equals(r11)
                    if (r11 == 0) goto L391
                    D7.d$c r11 = D7.d.c.f2683a
                    r2.a(r11)
                    goto L391
                L1dd:
                    java.util.Objects.toString(r1)
                    F7.I$a r11 = F7.I.a.f3983a
                    boolean r11 = r1.equals(r11)
                    if (r11 != 0) goto L1ea
                    goto L391
                L1ea:
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r11 = r2.f4027b
                    com.apple.android.music.mediaapi.models.MediaEntity r11 = r11.currentContainer()
                    r2.l = r13
                    B7.g$d r12 = B7.g.d.f952a
                    r2.h(r12)
                    E7.s r12 = E7.s.f3251a
                    t8.d r13 = p398t8.d.ERROR
                    r12.getClass()
                    E7.s.b(r11, r13)
                    E7.s.a(r11, r13)
                    r2.k()
                    r2.c()
                    r2.j()
                    r2.e()
                    goto L391
                L212:
                    java.util.Objects.toString(r1)
                    F7.I$a r11 = F7.I.a.f3983a
                    boolean r11 = r1.equals(r11)
                    if (r11 == 0) goto L224
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r11 = r2.f4027b
                    r11.reloadData()
                    goto L391
                L224:
                    boolean r11 = r1 instanceof F7.I.b
                    if (r11 == 0) goto L234
                    F7.I$b r1 = (F7.I.b) r1
                    java.lang.String r11 = r1.f3984a
                    r2.d(r11)
                    r2.e()
                    goto L391
                L234:
                    ai.n r11 = new ai.n
                    r11.<init>()
                    throw r11
                L23a:
                    java.util.Objects.toString(r1)
                    D7.d$a r11 = D7.d.a.f2681a
                    F7.v r12 = new F7.v
                    r12.<init>(r2, r13)
                    r2.getClass()
                    F7.I$a r13 = F7.I.a.f3983a
                    boolean r13 = r1.equals(r13)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r2.f4027b
                    if (r13 == 0) goto L25f
                    r12.invoke()
                    r2.g(r11)
                    r2.e()
                    r0.reloadData()
                    goto L391
                L25f:
                    boolean r11 = r1 instanceof F7.I.b
                    if (r11 == 0) goto L277
                    F7.I$b r1 = (F7.I.b) r1
                    java.lang.String r11 = r1.f3984a
                    java.util.Set r12 = r0.getItemIndexesById(r11)
                    if (r12 != 0) goto L26f
                    goto L391
                L26f:
                    r2.d(r11)
                    r2.e()
                    goto L391
                L277:
                    ai.n r11 = new ai.n
                    r11.<init>()
                    throw r11
                L27d:
                    boolean r12 = r11 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
                    if (r12 == 0) goto L284
                    com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r11 = (com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent) r11
                    goto L285
                L284:
                    r11 = r6
                L285:
                    if (r11 == 0) goto L391
                    F7.I$a r12 = F7.I.a.f3983a
                    boolean r12 = r1.equals(r12)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r2.f4027b
                    if (r12 == 0) goto L2b6
                    Qj.y0 r12 = r2.f4033h
                L293:
                    java.lang.Object r13 = r12.getValue()
                    r3 = r13
                    B7.i r3 = (B7.i) r3
                    r8 = 0
                    r9 = 0
                    r4 = 0
                    r5 = 0
                    r6 = 0
                    r7 = 0
                    r10 = 31
                    B7.i r1 = B7.i.a(r3, r4, r5, r6, r7, r8, r9, r10)
                    boolean r13 = r12.compareAndSet(r13, r1)
                    if (r13 == 0) goto L293
                    D7.d$d r12 = D7.d.C0028d.f2684a
                    r2.g(r12)
                    r0.onContainerRemovedFromLibrary(r11)
                    goto L391
                L2b6:
                    boolean r12 = r1 instanceof F7.I.b
                    if (r12 == 0) goto L2bd
                    F7.I$b r1 = (F7.I.b) r1
                    goto L2be
                L2bd:
                    r1 = r6
                L2be:
                    if (r1 == 0) goto L391
                    java.lang.String r12 = r1.f3984a
                    if (r12 != 0) goto L2c6
                    goto L391
                L2c6:
                    java.util.Set r1 = r0.getItemIndexesById(r12)
                    if (r1 != 0) goto L2ce
                    goto L391
                L2ce:
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    java.util.Iterator r1 = r1.iterator()
                L2d4:
                    boolean r3 = r1.hasNext()
                    if (r3 == 0) goto L316
                    java.lang.Object r3 = r1.next()
                    java.lang.Number r3 = (java.lang.Number) r3
                    int r3 = r3.intValue()
                    com.apple.android.music.mediaapi.models.MediaEntity r3 = r0.getItemAtPos(r3)
                    if (r3 == 0) goto L2d4
                    E7.s r4 = E7.s.f3251a
                    r4.getClass()
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
                    if (r4 == 0) goto L2f8
                    r4.setInMyLibrary(r13)
                L2f8:
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
                    if (r4 == 0) goto L301
                    r4.setDownloaded(r13)
                L301:
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
                    if (r4 == 0) goto L30a
                    r4.setActionButtonState(r13)
                L30a:
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r3.getLibraryAttributes()
                    if (r3 == 0) goto L2d4
                    r4 = 0
                    r3.setPersistentId(r4)
                    goto L2d4
                L316:
                    E7.r r13 = r2.f4029d
                    Nj.J0 r13 = r13.a()
                    r2.d(r12)
                    r2.e()
                    F7.C r12 = new F7.C
                    r12.<init>(r13, r2, r11, r6)
                    u3.a r11 = r2.f4026a
                    Nj.C1699g.c(r11, r6, r6, r12, r7)
                    goto L391
                L32d:
                    boolean r12 = r11 instanceof com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
                    if (r12 == 0) goto L335
                    com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r11 = (com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent) r11
                    r4 = r11
                    goto L336
                L335:
                    r4 = r6
                L336:
                    if (r4 == 0) goto L391
                    F7.I$a r11 = F7.I.a.f3983a
                    boolean r11 = r1.equals(r11)
                    if (r11 == 0) goto L36e
                    B7.g$d r11 = B7.g.d.f952a
                    r2.h(r11)
                    D7.d$a r11 = D7.d.a.f2681a
                    r2.g(r11)
                    Qj.y0 r11 = r2.f4033h
                L34c:
                    java.lang.Object r12 = r11.getValue()
                    r3 = r12
                    B7.i r3 = (B7.i) r3
                    r8 = 0
                    r9 = 1
                    r4 = 0
                    r5 = 0
                    r6 = 0
                    r7 = 0
                    r10 = 31
                    B7.i r13 = B7.i.a(r3, r4, r5, r6, r7, r8, r9, r10)
                    boolean r12 = r11.compareAndSet(r12, r13)
                    if (r12 == 0) goto L34c
                    r2.e()
                    E7.r r11 = r2.f4029d
                    r11.a()
                    goto L391
                L36e:
                    boolean r11 = r1 instanceof F7.I.b
                    if (r11 == 0) goto L375
                    F7.I$b r1 = (F7.I.b) r1
                    goto L376
                L375:
                    r1 = r6
                L376:
                    if (r1 == 0) goto L391
                    java.lang.String r3 = r1.f3984a
                    if (r3 != 0) goto L37d
                    goto L391
                L37d:
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r11 = r2.f4027b
                    java.util.Set r1 = r11.getItemIndexesById(r3)
                    if (r1 != 0) goto L386
                    goto L391
                L386:
                    F7.B r0 = new F7.B
                    r5 = 0
                    r0.<init>(r1, r2, r3, r4, r5)
                    u3.a r11 = r2.f4026a
                    Nj.C1699g.c(r11, r6, r6, r0, r7)
                L391:
                    kotlin.Unit r11 = kotlin.Unit.f62964a
                    return r11
            }
        }

        public c(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.c> r2) {
                r0 = this;
                r0.f39858b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f39858b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39857a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15343k
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c$a r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c$a
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.f39858b
                r1.<init>(r3)
                r4.f39857a = r2
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$4", f = "BaseCollectionViewModel.kt", l = {378}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39861b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39862a;

            public a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39862a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    r13 = this;
                    P9.c r14 = (P9.c) r14
                    com.apple.android.music.common.v0 r15 = r14.f15329a
                    java.lang.String r15 = r15.f41790a
                    if (r15 == 0) goto La2
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r13 = r13.f39862a
                    F7.x r13 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getLibraryStateMachine$p(r13)
                    com.apple.android.music.common.v0 r14 = r14.f15329a
                    r13.getClass()
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r13.f4027b
                    boolean r1 = r0.isCurrentCollection(r15)
                    int r14 = r14.f41791b
                    r2 = 0
                    r3 = 1
                    r4 = 2
                    if (r1 == 0) goto L44
                    com.apple.android.music.mediaapi.models.MediaEntity r15 = r0.currentContainer()
                    if (r15 == 0) goto L2f
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r15 = r15.getLibraryAttributes()
                    if (r15 == 0) goto L2f
                    r15.setLikeState(r14)
                L2f:
                    com.apple.android.music.mediaapi.models.MediaEntity r15 = r0.currentContainer()
                    if (r15 == 0) goto L3a
                    boolean r2 = r15.isFavorite()
                    goto L3d
                L3a:
                    if (r14 != r4) goto L3d
                    r2 = r3
                L3d:
                    r13.i(r2)
                    r0.onContainerFavoriteUpdated(r14)
                    goto La2
                L44:
                    com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemById(r15)
                    if (r0 == 0) goto L4f
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r0.getLibraryAttributes()
                    goto L50
                L4f:
                    r1 = 0
                L50:
                    if (r1 == 0) goto L55
                    r1.setLikeState(r14)
                L55:
                    if (r14 != r4) goto L59
                    r9 = r3
                    goto L5a
                L59:
                    r9 = r2
                L5a:
                    if (r0 == 0) goto L5f
                    r0.getTitle()
                L5f:
                    F7.K r13 = r13.f4030e
                    r13.getClass()
                    Qj.y0 r13 = r13.f3987a
                    java.lang.Object r14 = r13.getValue()
                    Jj.a r14 = (Jj.a) r14
                    java.lang.Object r14 = r14.get(r15)
                    D7.u$a r14 = (D7.u.a) r14
                    if (r14 != 0) goto L75
                    goto La2
                L75:
                    java.lang.Object r14 = r13.getValue()
                    r0 = r14
                    Jj.a r0 = (Jj.a) r0
                    java.lang.Object r1 = r0.get(r15)
                    r5 = r1
                    D7.u$a r5 = (D7.u.a) r5
                    if (r5 != 0) goto L86
                    goto L9c
                L86:
                    r8 = 0
                    r12 = 55
                    r6 = 0
                    r7 = 0
                    r10 = 0
                    r11 = 0
                    D7.u$a r1 = D7.u.a.a(r5, r6, r7, r8, r9, r10, r11, r12)
                    boolean r2 = kotlin.jvm.internal.l.c(r1, r5)
                    if (r2 == 0) goto L98
                    goto L9c
                L98:
                    Jj.a r0 = r0.S(r15, r1)
                L9c:
                    boolean r14 = r13.compareAndSet(r14, r0)
                    if (r14 == 0) goto L75
                La2:
                    kotlin.Unit r13 = kotlin.Unit.f62964a
                    return r13
            }
        }

        public d(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.d> r2) {
                r0 = this;
                r0.f39861b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f39861b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39860a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.l
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d$a r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d$a
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.f39861b
                r1.<init>(r3)
                r4.f39860a = r2
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$5", f = "BaseCollectionViewModel.kt", l = {387}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.j0 f39863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39865c;

        public e(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.e> r2) {
                r0 = this;
                r0.f39865c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$e r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$e
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f39865c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$e r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39864b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                Qj.j0 r4 = r4.f39863a
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                goto L30
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r5 = r4.f39865c     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                Qj.j0 r5 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$get_upsellBannerTitle$p(r5)     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                Q7.n$a r1 = Q7.n.f15730a     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                r4.f39863a = r5     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                r4.f39864b = r2     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                java.lang.Object r4 = r1.b(r4)     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                if (r4 != r0) goto L2d
                return r0
            L2d:
                r3 = r5
                r5 = r4
                r4 = r3
            L30:
                r4.setValue(r5)     // Catch: java.lang.Exception -> L34 java.util.concurrent.CancellationException -> L3a
                goto L37
            L34:
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()
            L37:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L3a:
                r4 = move-exception
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.a f39866a = null;

            static {
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$a
                    r0.<init>()
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.a.f39866a = r0
                    return
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.a
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = -1245636109(0xffffffffb5c119f3, float:-1.4387173E-6)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "InMemoryRefresh"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.b f39867a = null;

            static {
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$b r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$b
                    r0.<init>()
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.b.f39867a = r0
                    return
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.b
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = -46321298(0xfffffffffd3d316e, float:-1.5717547E37)
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "NetworkFetch"
                    return r0
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$nowPlaying$2$1", f = "BaseCollectionViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.q<com.apple.android.music.player.C3882a, java.util.List<? extends D7.h>, kotlin.coroutines.Continuation<? super D7.e>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ com.apple.android.music.player.C3882a f39868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.util.List f39869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39870c;

        public h(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.h> r2) {
                r0 = this;
                r0.f39870c = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(com.apple.android.music.player.C3882a r2, java.util.List<? extends D7.h> r3, kotlin.coroutines.Continuation<? super D7.e> r4) {
                r1 = this;
                com.apple.android.music.player.a r2 = (com.apple.android.music.player.C3882a) r2
                java.util.List r3 = (java.util.List) r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$h r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$h
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f39870c
                r0.<init>(r1, r4)
                r0.f39868a = r2
                java.util.List r3 = (java.util.List) r3
                r0.f39869b = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.a r3 = r2.f39868a
                java.util.List r0 = r2.f39869b
                java.util.List r0 = (java.util.List) r0
                boolean r1 = r3.f46320b
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f39870c
                if (r1 == 0) goto L19
                boolean r1 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$isPlayingFromThisCollection(r2, r3)
                if (r1 == 0) goto L19
                r1 = 1
                goto L1a
            L19:
                r1 = 0
            L1a:
                if (r1 == 0) goto L26
                java.util.Set r2 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$findMatchingRowIds(r2, r0, r3)
                D7.e r3 = new D7.e
                r3.<init>(r2)
                return r3
            L26:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$queueCapabilityState$1", f = "BaseCollectionViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.q<java.lang.Boolean, java.lang.Boolean, kotlin.coroutines.Continuation<? super D7.f>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f39871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f39872b;

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Boolean r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super D7.f> r4) {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r1 = r2.booleanValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r2 = r3.booleanValue()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$i r3 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$i
                r0 = 3
                r3.<init>(r0, r4)
                r3.f39871a = r1
                r3.f39872b = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r3.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r2 = r1.f39871a
                boolean r1 = r1.f39872b
                D7.f r0 = new D7.f
                r0.<init>(r2, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$reloadFromCloudServiceEvent$1", f = "BaseCollectionViewModel.kt", l = {897}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd f39874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39875c;

        public j(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.j> r3) {
                r0 = this;
                r0.f39874b = r1
                r0.f39875c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$j r2 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$j
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r1.f39874b
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f39875c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$j r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r7.f39875c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r7.f39873a
                r3 = 1
                if (r2 == 0) goto L17
                if (r2 != r3) goto Lf
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                goto L39
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.mediaapi.repository.MediaApiRepository r8 = r8.getInstance()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = r7.f39874b     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                Qj.g r8 = r8.queryEntityWithFlow(r2)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                Qj.a0 r2 = new Qj.a0     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r2.<init>(r8)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r7.f39873a = r3     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r8.<init>()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                java.lang.Object r8 = com.apple.android.music.library3.Q0.G(r2, r8, r7)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r8 != r1) goto L39
                return r1
            L39:
                java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                int r7 = r8.size()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                java.util.ListIterator r7 = r8.listIterator(r7)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
            L43:
                boolean r1 = r7.hasPrevious()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r2 = 0
                if (r1 == 0) goto L6c
                java.lang.Object r1 = r7.previous()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r4 = r1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                java.util.Set r5 = r4.getSources()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r5 == 0) goto L43
                java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r6.<init>(r3)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                boolean r5 = r5.contains(r6)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r5 != r3) goto L43
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r4 == 0) goto L43
                int r4 = r4.length     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r4 != 0) goto L6d
                goto L43
            L6c:
                r1 = r2
            L6d:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r1 != 0) goto L94
                int r7 = r8.size()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                java.util.ListIterator r7 = r8.listIterator(r7)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
            L79:
                boolean r8 = r7.hasPrevious()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r8 == 0) goto L90
                java.lang.Object r8 = r7.previous()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r1 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r1 == 0) goto L79
                int r1 = r1.length     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r1 != 0) goto L91
                goto L79
            L90:
                r8 = r2
            L91:
                r1 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
            L94:
                if (r1 == 0) goto La3
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r1.getData()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                if (r7 == 0) goto La3
                java.lang.Object r7 = p042bi.n.S(r7)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La7
                r2 = r7
            La7:
                if (r2 != 0) goto Laf
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                return r7
            Laf:
                r0.reconcileFromResync(r2)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                F7.x r7 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getLibraryStateMachine$p(r0)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                E7.r r8 = r7.f4029d     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r8.a()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r7.e()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getLoadTrigger$p(r0)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$a r8 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.a.f39866a     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r7.postValue(r8)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$publishContainerState(r0)     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                r2.getId()     // Catch: java.lang.Exception -> Ld1 java.util.concurrent.CancellationException -> Ld7
                goto Ld4
            Ld1:
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()
            Ld4:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            Ld7:
                r7 = move-exception
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1", f = "BaseCollectionViewModel.kt", l = {489}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ T f39880e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1$1$1", f = "BaseCollectionViewModel.kt", l = {488}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39881a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> f39882b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ T f39883c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.model.ArtworkVariantType f39884d;

            public a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r1, T r2, com.apple.android.music.model.ArtworkVariantType r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.k.a> r4) {
                    r0 = this;
                    r0.f39882b = r1
                    r0.f39883c = r2
                    r0.f39884d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k$a r3 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k$a
                    T extends com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f39883c
                    com.apple.android.music.model.ArtworkVariantType r1 = r2.f39884d
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f39882b
                    r3.<init>(r2, r0, r1, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k$a r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.k.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f39881a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L2b
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r4 = r3.f39882b
                    E7.c r4 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getArtworkResolver$p(r4)
                    r3.f39881a = r2
                    T extends com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f39883c
                    com.apple.android.music.model.ArtworkVariantType r2 = r3.f39884d
                    java.lang.Object r3 = r4.b(r1, r2, r3)
                    if (r3 != r0) goto L2b
                    return r0
                L2b:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public k(java.util.Set<? extends com.apple.android.music.model.ArtworkVariantType> r1, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r2, T r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.k> r4) {
                r0 = this;
                r0.f39878c = r1
                r0.f39879d = r2
                r0.f39880e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f39879d
                T extends com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.f39880e
                java.lang.Object r3 = r3.f39878c
                r0.<init>(r3, r1, r2, r5)
                r0.f39877b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f39876a
                T extends com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f39880e
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r9.f39879d
                r4 = 1
                if (r1 == 0) goto L19
                if (r1 != r4) goto L11
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                goto L57
            L11:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L19:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f39877b
                Nj.G r10 = (Nj.G) r10
                java.lang.Object r1 = r9.f39878c     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                r6 = 10
                int r6 = p042bi.p.A(r1, r6)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                r5.<init>(r6)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
            L33:
                boolean r6 = r1.hasNext()     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                if (r6 == 0) goto L4e
                java.lang.Object r6 = r1.next()     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                com.apple.android.music.model.ArtworkVariantType r6 = (com.apple.android.music.model.ArtworkVariantType) r6     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k$a r7 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k$a     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                r8 = 0
                r7.<init>(r3, r2, r6, r8)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                r6 = 3
                Nj.O r6 = Nj.C1699g.a(r10, r8, r8, r7, r6)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                r5.add(r6)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                goto L33
            L4e:
                r9.f39876a = r4     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                java.lang.Object r10 = G.b.d(r5, r9)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                if (r10 != r0) goto L57
                return r0
            L57:
                java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> L71
                com.apple.android.music.mediaapi.models.MediaEntity r9 = r3.getData()
                if (r9 == r2) goto L62
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            L62:
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$publishHeader(r3)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            L6b:
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            L71:
                r9 = move-exception
                throw r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements Qj.InterfaceC1832g<kotlin.Pair<? extends T, ? extends com.apple.android.music.mediaapi.models.MediaEntity[]>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g f39885a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f39886a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$trackDisplayItems_delegate$lambda$14$$inlined$map$1$2", f = "BaseCollectionViewModel.kt", l = {50}, m = "emit")
            public static final class C0472a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f39887a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39888b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.m.a f39889c;

                public C0472a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.m.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f39889c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f39887a = r2
                        int r2 = r1.f39888b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f39888b = r2
                        com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a r2 = r1.f39889c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39886a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.m.a.C0472a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a$a r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.m.a.C0472a) r0
                    int r1 = r0.f39888b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f39888b = r1
                    goto L18
                L13:
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f39887a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f39888b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L62
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    kotlin.Pair r5 = (kotlin.Pair) r5
                    java.lang.Object r5 = r5.component1()
                    com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                    if (r5 == 0) goto L51
                    java.util.Map r6 = r5.getRelationships()
                    if (r6 == 0) goto L51
                    java.lang.String r2 = "tracks"
                    java.lang.Object r6 = r6.get(r2)
                    com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
                    if (r6 == 0) goto L51
                    com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
                    goto L52
                L51:
                    r6 = 0
                L52:
                    kotlin.Pair r2 = new kotlin.Pair
                    r2.<init>(r5, r6)
                    r0.f39888b = r3
                    Qj.h r4 = r4.f39886a
                    java.lang.Object r4 = r4.emit(r2, r0)
                    if (r4 != r1) goto L62
                    return r1
                L62:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public m(Qj.InterfaceC1832g r1) {
                r0 = this;
                r0.<init>()
                r0.f39885a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a
                r0.<init>(r2)
                Qj.g r1 = r1.f39885a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements Qj.InterfaceC1832g<java.util.List<? extends D7.h>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.C1829e f39890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel f39891b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f39892a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel f39893b;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$trackDisplayItems_delegate$lambda$14$$inlined$map$2$2", f = "BaseCollectionViewModel.kt", l = {50}, m = "emit")
            public static final class C0473a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f39894a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39895b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.n.a f39896c;

                public C0473a(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.n.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f39896c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f39894a = r2
                        int r2 = r1.f39895b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f39895b = r2
                        com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a r2 = r1.f39896c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f39892a = r1
                    r0.f39893b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.n.a.C0473a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a$a r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.n.a.C0473a) r0
                    int r1 = r0.f39895b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f39895b = r1
                    goto L18
                L13:
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f39894a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f39895b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L53
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    kotlin.Pair r5 = (kotlin.Pair) r5
                    java.lang.Object r5 = r5.component1()
                    com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                    if (r5 == 0) goto L43
                    com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r6 = r4.f39893b
                    java.util.List r5 = r6.transformToTrackList(r5)
                    goto L44
                L43:
                    r5 = 0
                L44:
                    if (r5 != 0) goto L48
                    bi.x r5 = p042bi.x.f36258a
                L48:
                    r0.f39895b = r3
                    Qj.h r4 = r4.f39892a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L53
                    return r1
                L53:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public n(Qj.C1829e r1, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2) {
                r0 = this;
                r0.<init>()
                r0.f39890a = r1
                r0.f39891b = r2
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.util.List<? extends D7.h>> r3, kotlin.coroutines.Continuation r4) {
                r2 = this;
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1 = r2.f39891b
                r0.<init>(r3, r1)
                Qj.e r2 = r2.f39890a
                java.lang.Object r2 = r2.collect(r0, r4)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L12
                return r2
            L12:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$f r0 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$f
            r0.<init>()
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.Companion = r0
            return
    }

    public BaseCollectionViewModel(com.apple.android.music.viewmodel.a r3, com.apple.android.music.viewmodel.a r4, com.apple.android.music.library2.LibraryViewModel r5, com.apple.android.music.viewmodel.c r6, com.apple.android.music.figarometrics.events.PageRenderEvent r7) {
            r2 = this;
            r0 = 0
            java.lang.String r1 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r6, r1)
            r2.<init>(r3, r4, r5, r6)
            r3 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.persistentId = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.selectedItemIds = r3
            F7.J r4 = new F7.J
            r4.<init>()
            r2.autoPlay = r4
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            Qj.y0 r4 = Qj.z0.a(r4)
            r2._isPageSettled = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r2.isPageSettled = r4
            E7.i r4 = new E7.i
            r4.<init>()
            r2.playbackHelper = r4
            E7.g r4 = E7.g.f3220a
            r2.libraryHelper = r4
            E7.c r4 = new E7.c
            r5 = 0
            r4.<init>(r5)
            r2.artworkResolver = r4
            E7.f r6 = new E7.f
            r6.<init>(r4)
            r2.colorSchemeHelper = r6
            k7.e r4 = new k7.e
            r4.<init>()
            r2.classicalHelper = r4
            F7.x r4 = new F7.x
            u3.a r6 = androidx.lifecycle.c0.a(r2)
            r4.<init>(r6, r2)
            r2.libraryStateMachine = r4
            B7.e r4 = new B7.e
            int r6 = p258m7.f.f65148k
            m7.f r6 = m7.f.a.d()
            r4.<init>(r6)
            r2.headerState = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r2.errorLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r2.offlineBannerVisibleLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$b r6 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.b.f39867a
            r4.<init>(r6)
            r2.loadTrigger = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            java.util.Set r3 = p042bi.v.R0(r3)
            r4.<init>(r3)
            r2.selectedItemStateLiveData = r4
            r2.metricsPageRenderEvent = r7
            Qj.y0 r3 = Qj.z0.a(r5)
            r2._upsellBannerTitle = r3
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r3)
            r2.upsellBannerTitle = r3
            F7.f r3 = new F7.f
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.nowPlaying$delegate = r3
            com.apple.android.music.player.e r3 = com.apple.android.music.player.C3890e.f46359a
            r3.getClass()
            Qj.l0 r3 = com.apple.android.music.player.C3890e.f46369k
            Qj.l0 r4 = com.apple.android.music.player.C3890e.f46367i
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$i r6 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$i
            r7 = 3
            r6.<init>(r7, r5)
            Qj.f0 r7 = new Qj.f0
            r7.<init>(r3, r4, r6)
            Xj.c r3 = Nj.Y.f13596a
            Qj.g r3 = com.apple.android.music.library3.Q0.z(r7, r3)
            Qj.g r3 = com.apple.android.music.library3.Q0.o(r3)
            u3.a r4 = androidx.lifecycle.c0.a(r2)
            r6 = 2
            Qj.w0 r7 = Qj.u0.a.a(r6)
            D7.f r1 = D7.f.f2686c
            Qj.l0 r3 = com.apple.android.music.library3.Q0.E(r3, r4, r7, r1)
            r2.queueCapabilityState = r3
            ja.u0 r3 = p202ja.C5143u0.f60961a
            r3.getClass()
            Qj.b0 r3 = p202ja.C5143u0.l()
            u3.a r4 = androidx.lifecycle.c0.a(r2)
            Qj.w0 r7 = Qj.u0.a.a(r6)
            boolean r1 = p202ja.C5143u0.c()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            Qj.l0 r3 = com.apple.android.music.library3.Q0.E(r3, r4, r7, r1)
            r2.motionEnabled = r3
            F7.i r3 = new F7.i
            r3.<init>(r0)
            ai.t r3 = p020ai.l.b(r3)
            r2._isAddMusicMode$delegate = r3
            F7.j r3 = new F7.j
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.isAddMusicMode$delegate = r3
            Ba.i r3 = new Ba.i
            r4 = 1
            r3.<init>(r2, r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.result$delegate = r3
            F7.k r3 = new F7.k
            r3.<init>(r0)
            ai.t r3 = p020ai.l.b(r3)
            r2._footerData$delegate = r3
            F7.l r3 = new F7.l
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.footerData$delegate = r3
            F7.m r3 = new F7.m
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2._actionButtonState$delegate = r3
            F7.n r3 = new F7.n
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.actionButtonState$delegate = r3
            F7.o r3 = new F7.o
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.trackDisplayItems$delegate = r3
            F7.p r3 = new F7.p
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.trackListFlow$delegate = r3
            Nj.D$a r3 = Nj.D.a.f13561a
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$l r4 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$l
            r4.<init>(r3)
            r2.coroutineExceptionHandler = r4
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a r7 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a
            r7.<init>(r2, r5)
            Nj.C1699g.c(r3, r4, r5, r7, r6)
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b r7 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b
            r7.<init>(r2, r5)
            Nj.C1699g.c(r3, r4, r5, r7, r6)
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c r7 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c
            r7.<init>(r2, r5)
            Nj.C1699g.c(r3, r4, r5, r7, r6)
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d r7 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d
            r7.<init>(r2, r5)
            Nj.C1699g.c(r3, r4, r5, r7, r6)
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            Xj.b r7 = Xj.b.f26480b
            ei.e r4 = r7.plus(r4)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$e r7 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$e
            r7.<init>(r2, r5)
            Nj.C1699g.c(r3, r4, r5, r7, r6)
            return
    }

    private static final Qj.j0 _actionButtonState_delegate$lambda$8(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1) {
            r0 = 0
            com.apple.android.music.collection.mediaapi.viewmodel.b r1 = r1.getActionButtonState(r0)
            Qj.y0 r1 = Qj.z0.a(r1)
            return r1
    }

    private static final Qj.j0 _footerData_delegate$lambda$6() {
            r0 = 0
            Qj.y0 r0 = Qj.z0.a(r0)
            return r0
    }

    private static final Qj.j0 _isAddMusicMode_delegate$lambda$1() {
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r0)
            return r0
    }

    public static final /* synthetic */ java.util.Set access$findMatchingRowIds(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0, java.util.List r1, com.apple.android.music.player.C3882a r2) {
            java.util.Set r0 = r0.findMatchingRowIds(r1, r2)
            return r0
    }

    public static final /* synthetic */ E7.c access$getArtworkResolver$p(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            E7.c r0 = r0.artworkResolver
            return r0
    }

    public static final /* synthetic */ Qj.n0 access$getContainerLibraryAttributes(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.n0 r0 = r0.getContainerLibraryAttributes()
            return r0
    }

    public static final /* synthetic */ F7.x access$getLibraryStateMachine$p(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            F7.x r0 = r0.libraryStateMachine
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getLoadTrigger$p(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g> r0 = r0.loadTrigger
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_upsellBannerTitle$p(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.j0<java.lang.String> r0 = r0._upsellBannerTitle
            return r0
    }

    public static final /* synthetic */ boolean access$isPlayingFromThisCollection(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0, com.apple.android.music.player.C3882a r1) {
            boolean r0 = r0.isPlayingFromThisCollection(r1)
            return r0
    }

    public static final /* synthetic */ void access$publishActionButton(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            r0.publishActionButton()
            return
    }

    public static final /* synthetic */ void access$publishContainerState(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            r0.publishContainerState()
            return
    }

    public static final /* synthetic */ void access$publishFooter(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            r0.publishFooter()
            return
    }

    public static final /* synthetic */ void access$publishHeader(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            r0.publishHeader()
            return
    }

    public static final /* synthetic */ void access$refreshHeaderAndArtwork(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            r0.refreshHeaderAndArtwork()
            return
    }

    private final com.apple.android.music.collection.mediaapi.viewmodel.C3348b actionButtonFor(B7.h r6) {
            r5 = this;
            E7.g r0 = r5.libraryHelper
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r5.getData()
            boolean r5 = r5.isShowOfflineContentOnly()
            r0.getClass()
            java.lang.String r0 = "displayState"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            r2 = 2132017703(0x7f140227, float:1.9673692E38)
            if (r5 == 0) goto L20
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r5.<init>(r6, r2, r0, r0)
            return r5
        L20:
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            r3 = 1
            if (r5 == 0) goto L31
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r5 = r5.isReady()
            if (r5 != r3) goto L31
            r5 = r3
            goto L32
        L31:
            r5 = r0
        L32:
            if (r5 != 0) goto L3c
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r5.<init>(r6, r2, r3, r3)
            return r5
        L3c:
            if (r1 != 0) goto L46
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r5.<init>(r6, r2, r0, r3)
            return r5
        L46:
            B7.h$e r5 = B7.h.e.f958a
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L56
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r5.<init>(r6, r2, r3, r3)
            goto L9b
        L56:
            B7.h$c r5 = B7.h.c.f956a
            boolean r5 = r6.equals(r5)
            r4 = 2132017705(0x7f140229, float:1.9673696E38)
            if (r5 == 0) goto L69
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD
            r5.<init>(r6, r4, r3, r3)
            goto L9b
        L69:
            B7.h$b r5 = B7.h.b.f955a
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L79
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING
            r5.<init>(r6, r4, r3, r3)
            goto L9b
        L79:
            B7.h$a r5 = B7.h.a.f954a
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L8c
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED
            r0 = 2132017706(0x7f14022a, float:1.9673698E38)
            r5.<init>(r6, r0, r3, r3)
            goto L9b
        L8c:
            B7.h$d r5 = B7.h.d.f957a
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto La2
            com.apple.android.music.collection.mediaapi.viewmodel.b r5 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING
            r5.<init>(r6, r2, r0, r3)
        L9b:
            r1.getTitle()
            r5.toString()
            return r5
        La2:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
    }

    private static final Qj.x0 actionButtonState_delegate$lambda$9(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.j0 r0 = r0.get_actionButtonState()
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.H b(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g r1) {
            androidx.lifecycle.H r0 = result_delegate$lambda$5$lambda$4(r0, r1)
            return r0
    }

    public static /* synthetic */ Qj.x0 c(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.x0 r0 = trackDisplayItems_delegate$lambda$14(r0)
            return r0
    }

    private final p258m7.f computeColorScheme(com.apple.android.music.mediaapi.models.MediaEntity r9, boolean r10, boolean r11, boolean r12) {
            r8 = this;
            r0 = 1
            Qj.x0 r1 = r8.isAddMusicMode()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto Lc9
            m7.c$a r1 = p258m7.c.f65114g
            r1.getClass()
            ai.t r1 = p202ja.C5107c.f60728X
            java.lang.Object r1 = r1.getValue()
            Qj.x0 r1 = (Qj.x0) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L2c
            goto Lc9
        L2c:
            E7.f r8 = r8.colorSchemeHelper
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r8.getClass()
            java.lang.String r2 = "entity"
            kotlin.jvm.internal.l.g(r9, r2)
            if (r10 == 0) goto L41
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            goto L43
        L41:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
        L43:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r2 = r9.getEditorialVideo(r2)
            E7.c r8 = r8.f3219a
            r3 = 0
            if (r10 == 0) goto L86
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r5 = r9.getEditorialVideo(r4)
            E7.c$c r6 = r8.d(r9, r0, r5, r12)
            java.lang.String r6 = r6.f3209a
            if (r6 == 0) goto L63
            if (r11 == 0) goto L63
            int r7 = r6.length()
            if (r7 <= 0) goto L63
            goto L64
        L63:
            r6 = r3
        L64:
            if (r6 == 0) goto L77
            if (r5 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.Gradient r5 = r5.getPreviewFrameArtworkGradient()
            if (r5 != 0) goto L7f
        L6e:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r4.getFallbackArt()
            com.apple.android.music.mediaapi.models.internals.Gradient r5 = r9.getEditorialArtworkGradient(r4, r0)
            goto L7f
        L77:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r4.getFallbackArt()
            com.apple.android.music.mediaapi.models.internals.Gradient r5 = r9.getEditorialArtworkGradient(r4, r0)
        L7f:
            if (r5 == 0) goto L86
            java.lang.String r4 = r5.getColor()
            goto L87
        L86:
            r4 = r3
        L87:
            r0 = r0 ^ r10
            if (r4 == 0) goto L8b
            goto Lb3
        L8b:
            if (r10 != 0) goto L90
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            goto L92
        L90:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
        L92:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = r9.getEditorialVideo(r4)
            E7.c$a r0 = E7.c.c(r9, r0, r4)
            E7.c$c r8 = r8.d(r9, r10, r4, r12)
            java.lang.String r8 = r8.f3209a
            if (r8 == 0) goto Lab
            if (r11 == 0) goto Lab
            int r9 = r8.length()
            if (r9 <= 0) goto Lab
            goto Lac
        Lab:
            r8 = r3
        Lac:
            if (r8 == 0) goto Lb1
            java.lang.String r4 = r0.f3207a
            goto Lb3
        Lb1:
            java.lang.String r4 = r0.f3208b
        Lb3:
            if (r4 != 0) goto Lbc
            int r8 = p258m7.f.f65148k
            m7.f r8 = m7.f.a.d()
            return r8
        Lbc:
            int r8 = p258m7.f.f65148k
            if (r2 == 0) goto Lc4
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r2.getPreviewFrame()
        Lc4:
            m7.f r8 = m7.f.a.c(r1, r4, r3)
            return r8
        Lc9:
            int r8 = p258m7.f.f65148k
            m7.f r8 = m7.f.a.d()
            return r8
    }

    public static /* synthetic */ Qj.x0 d(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.x0 r0 = footerData_delegate$lambda$7(r0)
            return r0
    }

    public static /* synthetic */ Qj.x0 e(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.x0 r0 = actionButtonState_delegate$lambda$9(r0)
            return r0
    }

    public static /* synthetic */ Qj.j0 f() {
            Qj.j0 r0 = _footerData_delegate$lambda$6()
            return r0
    }

    public static /* synthetic */ <T extends com.apple.android.music.mediaapi.models.MediaEntity> java.lang.Object fetchLibraryAttributesFromSource$suspendImpl(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<T> r0, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r1) {
            r0 = 0
            return r0
    }

    private final java.util.Set<D7.s> findMatchingRowIds(java.util.List<D7.h> r8, com.apple.android.music.player.C3882a r9) {
            r7 = this;
            java.lang.String r7 = r9.f46319a
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        Ld:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L47
            java.lang.Object r1 = r8.next()
            D7.h r1 = (D7.h) r1
            r2 = 0
            r3 = 1
            if (r7 == 0) goto L29
            D7.s r4 = r1.f2691a
            java.lang.String r4 = r4.f2742a
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L29
            r4 = r3
            goto L2a
        L29:
            r4 = r2
        L2a:
            java.lang.Long r5 = r9.f46323e
            if (r5 == 0) goto L39
            D7.n r6 = r1.f2693c
            java.lang.Long r6 = r6.f2712b
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L39
            r2 = r3
        L39:
            D7.s r1 = r1.f2691a
            if (r4 != 0) goto L41
            if (r2 == 0) goto L40
            goto L41
        L40:
            r1 = 0
        L41:
            if (r1 == 0) goto Ld
            r0.add(r1)
            goto Ld
        L47:
            return r0
    }

    private static final Qj.x0 footerData_delegate$lambda$7(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.j0 r0 = r0.get_footerData()
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    public static /* synthetic */ Qj.x0 g(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.x0 r0 = isAddMusicMode_delegate$lambda$2(r0)
            return r0
    }

    private final Qj.n0<com.apple.android.music.mediaapi.models.internals.LibraryAttributes> getContainerLibraryAttributes() {
            r0 = this;
            F7.x r0 = r0.libraryStateMachine
            Qj.k0 r0 = r0.f4035j
            return r0
    }

    private final Qj.x0<java.util.List<D7.h>> getTrackDisplayItems() {
            r0 = this;
            ai.k r0 = r0.trackDisplayItems$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    private final Qj.j0<com.apple.android.music.collection.mediaapi.viewmodel.C3348b> get_actionButtonState() {
            r0 = this;
            ai.k r0 = r0._actionButtonState$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.j0 r0 = (Qj.j0) r0
            return r0
    }

    private final Qj.j0<A7.a> get_footerData() {
            r0 = this;
            ai.k r0 = r0._footerData$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.j0 r0 = (Qj.j0) r0
            return r0
    }

    private final Qj.j0<java.lang.Boolean> get_isAddMusicMode() {
            r0 = this;
            ai.k r0 = r0._isAddMusicMode$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.j0 r0 = (Qj.j0) r0
            return r0
    }

    public static /* synthetic */ Qj.InterfaceC1832g h(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.g r0 = trackListFlow_delegate$lambda$15(r0)
            return r0
    }

    public static /* synthetic */ boolean i(kotlin.Pair r0, kotlin.Pair r1) {
            boolean r0 = trackDisplayItems_delegate$lambda$14$lambda$11(r0, r1)
            return r0
    }

    private static final Qj.x0 isAddMusicMode_delegate$lambda$2(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.j0 r0 = r0.get_isAddMusicMode()
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    private final boolean isPlayingFromThisCollection(com.apple.android.music.player.C3882a r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getData()
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            java.lang.String r1 = r5.f46321c
            r2 = 1
            if (r1 == 0) goto L23
            java.lang.String r3 = r4.catalogId()
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L21
            java.lang.String r3 = r4.getId()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L23
        L21:
            r1 = r2
            goto L24
        L23:
            r1 = r0
        L24:
            java.lang.Long r5 = r5.f46322d
            if (r5 == 0) goto L34
            java.lang.Long r4 = r4.getPersistentId()
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L34
            r4 = r2
            goto L35
        L34:
            r4 = r0
        L35:
            if (r1 != 0) goto L3b
            if (r4 == 0) goto L3a
            goto L3b
        L3a:
            return r0
        L3b:
            return r2
    }

    public static /* synthetic */ androidx.lifecycle.H j(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            androidx.lifecycle.H r0 = result_delegate$lambda$5(r0)
            return r0
    }

    public static /* synthetic */ Qj.InterfaceC1832g k(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.g r0 = startLibraryStateMachine$lambda$19(r0)
            return r0
    }

    public static /* synthetic */ Qj.j0 l() {
            Qj.j0 r0 = _isAddMusicMode_delegate$lambda$1()
            return r0
    }

    public static /* synthetic */ Qj.j0 m(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.j0 r0 = _actionButtonState_delegate$lambda$8(r0)
            return r0
    }

    public static /* synthetic */ Qj.x0 n(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.x0 r0 = nowPlaying_delegate$lambda$0(r0)
            return r0
    }

    private static final Qj.x0 nowPlaying_delegate$lambda$0(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r5) {
            Qj.l0 r0 = com.apple.android.music.player.C3890e.f46365g
            Qj.x0 r1 = r5.getTrackDisplayItems()
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$h r2 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$h
            r3 = 0
            r2.<init>(r5, r3)
            Qj.f0 r4 = new Qj.f0
            r4.<init>(r0, r1, r2)
            Xj.c r0 = Nj.Y.f13596a
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r0 = com.apple.android.music.library3.Q0.o(r0)
            u3.a r5 = androidx.lifecycle.c0.a(r5)
            r1 = 2
            Qj.w0 r1 = Qj.u0.a.a(r1)
            Qj.l0 r5 = com.apple.android.music.library3.Q0.E(r0, r5, r1, r3)
            return r5
    }

    private final void publishActionButton() {
            r2 = this;
            Qj.j0 r0 = r2.get_actionButtonState()
            r1 = 0
            com.apple.android.music.collection.mediaapi.viewmodel.b r2 = r2.getActionButtonState(r1)
            r0.setValue(r2)
            return
    }

    private final void publishContainerState() {
            r0 = this;
            r0.publishHeader()
            r0.publishFooter()
            r0.publishActionButton()
            return
    }

    private final void publishFooter() {
            r2 = this;
            Qj.j0 r0 = r2.get_footerData()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.getData()
            if (r1 == 0) goto Lf
            A7.a r2 = r2.transformToFooter(r1)
            goto L10
        Lf:
            r2 = 0
        L10:
            r0.setValue(r2)
            return
    }

    private final void publishHeader() {
            r19 = this;
            r0 = r19
            r1 = 1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.getData()
            if (r2 != 0) goto La
            return
        La:
            E7.c r3 = r0.artworkResolver
            boolean r4 = r0.isTablet
            r3.getClass()
            if (r4 == 0) goto L15
        L13:
            r4 = 0
            goto L59
        L15:
            boolean r4 = r2 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r4 == 0) goto L39
            boolean r4 = r2.isUserCreatedPlaylist()
            if (r4 == 0) goto L39
            boolean r4 = E7.c.a(r2)
            if (r4 != 0) goto L37
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            boolean r5 = r2.hasEditorialVideo(r4)
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r4.getFallbackArt()
            boolean r4 = r2.hasEditorialArtwork(r4)
            if (r5 != 0) goto L37
            if (r4 == 0) goto L13
        L37:
            r4 = r1
            goto L59
        L39:
            boolean r4 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r4 != 0) goto L55
            boolean r4 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r4 == 0) goto L42
            goto L55
        L42:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            boolean r5 = r2.hasEditorialVideo(r4)
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r4.getFallbackArt()
            boolean r4 = r2.hasEditorialArtwork(r4)
            if (r5 != 0) goto L37
            if (r4 == 0) goto L13
            goto L37
        L55:
            boolean r4 = E7.c.a(r2)
        L59:
            Qj.x0<java.lang.Boolean> r5 = r0.motionEnabled
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            boolean r6 = r0.getHasNetworkConnection()
            m7.f r7 = r0.computeColorScheme(r2, r4, r5, r6)
            B7.e r8 = r0.headerState
            B7.d r9 = r0.transformToHeaderMetadata(r2)
            E7.c r0 = r0.artworkResolver
            r0.getClass()
            java.lang.String r10 = "colorScheme"
            kotlin.jvm.internal.l.g(r7, r10)
            r10 = r4 ^ 1
            if (r4 != 0) goto L84
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r11 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            goto L86
        L84:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r11 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
        L86:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r11 = r2.getEditorialVideo(r11)
            if (r4 == 0) goto L8f
            com.apple.android.music.model.ArtworkVariantType r12 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            goto L91
        L8f:
            com.apple.android.music.model.ArtworkVariantType r12 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
        L91:
            boolean r13 = E7.c.e(r2)
            r14 = 0
            if (r13 == 0) goto L12c
            java.lang.Long r13 = r2.getPersistentId()
            r16 = r4
            if (r13 == 0) goto L124
            long r3 = r13.longValue()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r2.getLibraryAttributes()
            if (r13 == 0) goto Laf
            java.util.Map r13 = r13.getAllArtworkTokens()
            goto Lb0
        Laf:
            r13 = r14
        Lb0:
            if (r13 == 0) goto Lbb
            java.lang.Object r17 = r13.get(r12)
            java.lang.String r17 = (java.lang.String) r17
            r15 = r17
            goto Lbc
        Lbb:
            r15 = r14
        Lbc:
            if (r13 == 0) goto Lc7
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r1 = r13.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            goto Lc8
        Lc7:
            r1 = r14
        Lc8:
            if (r15 == 0) goto Ld0
            int r13 = r15.length()
            if (r13 != 0) goto Ld9
        Ld0:
            if (r1 == 0) goto L12e
            int r13 = r1.length()
            if (r13 != 0) goto Ld9
            goto L12e
        Ld9:
            oi.l<java.lang.String, java.lang.String> r13 = r0.f3205a
            if (r15 == 0) goto Lfa
            int r18 = r15.length()
            if (r18 != 0) goto Le4
            goto Lfa
        Le4:
            java.lang.String r15 = com.apple.android.music.common.N.q(r3, r15, r12)
            java.lang.Object r15 = r13.invoke(r15)
            java.lang.String r15 = (java.lang.String) r15
            if (r15 == 0) goto Lfa
            E7.c$c r1 = new E7.c$c
            E7.c$b r3 = E7.c.b.LIBRARY
            r1.<init>(r15, r3)
        Lf7:
            r3 = r16
            goto L146
        Lfa:
            com.apple.android.music.model.ArtworkVariantType r15 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r12 == r15) goto L11c
            if (r1 == 0) goto L11c
            int r18 = r1.length()
            if (r18 != 0) goto L107
            goto L11c
        L107:
            java.lang.String r1 = com.apple.android.music.common.N.q(r3, r1, r15)
            java.lang.Object r1 = r13.invoke(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L11c
            E7.c$c r3 = new E7.c$c
            E7.c$b r4 = E7.c.b.LIBRARY
            r3.<init>(r1, r4)
        L11a:
            r1 = r3
            goto Lf7
        L11c:
            E7.c$c r1 = new E7.c$c
            E7.c$b r3 = E7.c.b.LIBRARY
            r1.<init>(r14, r3)
            goto Lf7
        L124:
            E7.c$c r1 = new E7.c$c
            E7.c$b r3 = E7.c.b.LIBRARY
            r1.<init>(r14, r3)
            goto Lf7
        L12c:
            r16 = r4
        L12e:
            if (r16 != 0) goto L133
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            goto L135
        L133:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
        L135:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = r1.getFallbackArt()
            r3 = 1
            java.lang.String r1 = r2.getEditorialArtworkImageUrl(r1, r3)
            E7.c$c r3 = new E7.c$c
            E7.c$b r4 = E7.c.b.CATALOG
            r3.<init>(r1, r4)
            goto L11a
        L146:
            E7.c$c r4 = r0.d(r2, r3, r11, r6)
            java.lang.String r6 = r4.f3209a
            if (r6 == 0) goto L157
            if (r5 == 0) goto L157
            int r5 = r6.length()
            if (r5 <= 0) goto L157
            goto L158
        L157:
            r6 = r14
        L158:
            E7.c$a r5 = E7.c.c(r2, r10, r11)
            java.lang.String r10 = r5.f3208b
            if (r10 == 0) goto L16e
            int r10 = com.apple.android.music.utils.F.o(r10)
            long r14 = F3.m.c(r10)
            V0.y r10 = new V0.y
            r10.<init>(r14)
            goto L16f
        L16e:
            r10 = 0
        L16f:
            if (r6 == 0) goto L174
            E7.c$b r4 = r4.f3210b
            goto L176
        L174:
            E7.c$b r4 = r1.f3210b
        L176:
            if (r3 == 0) goto L19a
            if (r6 == 0) goto L18e
            if (r11 == 0) goto L182
            com.apple.android.music.mediaapi.models.internals.Artwork r14 = r11.getPreviewFrame()
            if (r14 != 0) goto L19b
        L182:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r14 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r14 = r14.getFallbackArt()
            r15 = 1
            com.apple.android.music.mediaapi.models.internals.Artwork r14 = r2.getEditorialArtwork(r14, r15)
            goto L19b
        L18e:
            r15 = 1
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r14 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r14 = r14.getFallbackArt()
            com.apple.android.music.mediaapi.models.internals.Artwork r14 = r2.getEditorialArtwork(r14, r15)
            goto L19b
        L19a:
            r14 = 0
        L19b:
            boolean r15 = r7.f65118c
            java.lang.String r1 = r1.f3209a
            if (r6 == 0) goto L1c3
            if (r11 == 0) goto L1ab
            java.lang.String r0 = r11.getPreviewFrameImageUrl()
            if (r0 != 0) goto L1aa
            goto L1ab
        L1aa:
            r1 = r0
        L1ab:
            java.lang.String r0 = r5.f3207a
            if (r0 == 0) goto L1bd
            int r0 = com.apple.android.music.utils.F.o(r0)
            long r10 = F3.m.c(r0)
            V0.y r0 = new V0.y
            r0.<init>(r10)
            r10 = r0
        L1bd:
            B7.a$a r0 = new B7.a$a
            r0.<init>(r6, r1, r10)
            goto L206
        L1c3:
            q8.W2 r0 = r0.f3206b
            if (r3 == 0) goto L1fc
            boolean r5 = E7.c.a(r2)
            if (r5 != 0) goto L1e9
            if (r11 != 0) goto L1e9
            if (r14 == 0) goto L1e4
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto L1dc
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = r5.getArtwork()
            goto L1dd
        L1dc:
            r5 = 0
        L1dd:
            boolean r5 = r14.equals(r5)
            if (r5 != 0) goto L1e4
            goto L1e9
        L1e4:
            int r0 = r0.b(r2)
            goto L200
        L1e9:
            if (r1 == 0) goto L1f4
            int r5 = r1.length()
            if (r5 != 0) goto L1f2
            goto L1f4
        L1f2:
            r0 = 0
            goto L200
        L1f4:
            r0.getClass()
            int r0 = p338q8.W2.O(r2, r15)
            goto L200
        L1fc:
            int r0 = r0.b(r2)
        L200:
            B7.a$b r2 = new B7.a$b
            r2.<init>(r1, r0, r10)
            r0 = r2
        L206:
            E7.c$b r1 = E7.c.b.CATALOG
            if (r4 != r1) goto L21d
            if (r14 == 0) goto L21d
            java.lang.String[] r1 = r14.getImageTraits()
            if (r1 == 0) goto L21d
            java.lang.String r2 = "hasTitle"
            boolean r1 = p042bi.n.N(r1, r2)
            r2 = 1
            if (r1 != r2) goto L21d
            r1 = r2
            goto L21e
        L21d:
            r1 = 0
        L21e:
            java.util.Objects.toString(r12)
            java.util.Objects.toString(r4)
            r0.toString()
            B7.b r2 = new B7.b
            r2.<init>(r0, r1)
            r8.getClass()
            z0.C0 r0 = r8.f943d
            z0.C0 r1 = r8.f942c
            z0.C0 r4 = r8.f941b
            z0.C0 r5 = r8.f940a
            M0.g r6 = M0.n.j()
            boolean r8 = r6 instanceof M0.C1640b
            if (r8 == 0) goto L242
            M0.b r6 = (M0.C1640b) r6
            goto L243
        L242:
            r6 = 0
        L243:
            if (r6 == 0) goto L2c8
            r13 = 0
            M0.b r6 = r6.C(r13, r13)
            if (r6 == 0) goto L2c8
            M0.g r8 = r6.j()     // Catch: java.lang.Throwable -> L2c1
            java.lang.Object r10 = r5.getValue()     // Catch: java.lang.Throwable -> L2bc
            B7.d r10 = (B7.d) r10     // Catch: java.lang.Throwable -> L2bc
            boolean r10 = kotlin.jvm.internal.l.c(r10, r9)     // Catch: java.lang.Throwable -> L2bc
            if (r10 != 0) goto L25f
            r5.setValue(r9)     // Catch: java.lang.Throwable -> L2bc
        L25f:
            java.lang.Object r5 = r4.getValue()     // Catch: java.lang.Throwable -> L2bc
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L2bc
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> L2bc
            if (r5 == r3) goto L272
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L2bc
            r4.setValue(r3)     // Catch: java.lang.Throwable -> L2bc
        L272:
            java.lang.Object r3 = r1.getValue()     // Catch: java.lang.Throwable -> L2bc
            B7.b r3 = (B7.b) r3     // Catch: java.lang.Throwable -> L2bc
            boolean r3 = kotlin.jvm.internal.l.c(r3, r2)     // Catch: java.lang.Throwable -> L2bc
            if (r3 != 0) goto L281
            r1.setValue(r2)     // Catch: java.lang.Throwable -> L2bc
        L281:
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L2bc
            m7.f r1 = (p258m7.f) r1     // Catch: java.lang.Throwable -> L2bc
            java.lang.String r2 = "other"
            kotlin.jvm.internal.l.g(r1, r2)     // Catch: java.lang.Throwable -> L2bc
            boolean r2 = r1.f65118c     // Catch: java.lang.Throwable -> L2bc
            if (r15 != r2) goto L2a9
            int r2 = r7.f65116a     // Catch: java.lang.Throwable -> L2bc
            int r3 = r1.f65116a     // Catch: java.lang.Throwable -> L2bc
            if (r2 != r3) goto L2a9
            int r2 = r7.f65117b     // Catch: java.lang.Throwable -> L2bc
            int r3 = r1.f65117b     // Catch: java.lang.Throwable -> L2bc
            if (r2 != r3) goto L2a9
            int r2 = r7.f65149i     // Catch: java.lang.Throwable -> L2bc
            int r3 = r1.f65149i     // Catch: java.lang.Throwable -> L2bc
            if (r2 != r3) goto L2a9
            int r2 = r7.f65150j     // Catch: java.lang.Throwable -> L2bc
            int r1 = r1.f65150j     // Catch: java.lang.Throwable -> L2bc
            if (r2 != r1) goto L2a9
            goto L2ac
        L2a9:
            r0.setValue(r7)     // Catch: java.lang.Throwable -> L2bc
        L2ac:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2bc
            M0.g.q(r8)     // Catch: java.lang.Throwable -> L2c1
            M0.i r0 = r6.w()
            r0.a()
            r6.c()
            return
        L2bc:
            r0 = move-exception
            M0.g.q(r8)     // Catch: java.lang.Throwable -> L2c1
            throw r0     // Catch: java.lang.Throwable -> L2c1
        L2c1:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L2c3
        L2c3:
            r0 = move-exception
            r6.c()
            throw r0
        L2c8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot create a mutable snapshot of an read-only snapshot"
            r0.<init>(r1)
            throw r0
    }

    private final void refreshHeaderAndArtwork() {
            r0 = this;
            r0.publishHeader()
            r0.resolveLibraryArtworkIfNeeded()
            return
    }

    private final void resolveLibraryArtworkIfNeeded() {
            r11 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getData()
            if (r0 != 0) goto L8
            goto Le4
        L8:
            E7.c r1 = r11.artworkResolver
            B7.e r2 = r11.headerState
            z0.C0 r2 = r2.f941b
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            Qj.x0<java.lang.Boolean> r3 = r11.motionEnabled
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            boolean r4 = r11.getHasNetworkConnection()
            r1.getClass()
            boolean r5 = E7.c.e(r0)
            bi.z r6 = p042bi.z.f36260a
            r7 = 0
            if (r5 != 0) goto L36
            goto Lde
        L36:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r0.getLibraryAttributes()
            if (r5 == 0) goto Lde
            java.util.Map r5 = r5.getAllArtworkTokens()
            if (r5 != 0) goto L44
            goto Lde
        L44:
            if (r2 == 0) goto L49
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            goto L4b
        L49:
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.MOTION
        L4b:
            if (r2 == 0) goto L50
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            goto L52
        L50:
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
        L52:
            java.lang.Object r8 = r5.get(r2)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r8 == 0) goto L60
            int r8 = r8.length()
            if (r8 != 0) goto L71
        L60:
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r8 = r5.get(r2)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r8 == 0) goto L70
            int r8 = r8.length()
            if (r8 != 0) goto L71
        L70:
            r2 = r7
        L71:
            if (r3 == 0) goto L8d
            if (r4 == 0) goto L8d
            java.lang.Object r3 = r5.get(r6)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto L8d
            int r3 = r3.length()
            if (r3 != 0) goto L84
            goto L8d
        L84:
            com.apple.android.music.model.ArtworkVariantType[] r2 = new com.apple.android.music.model.ArtworkVariantType[]{r6, r2}
            java.util.List r2 = p042bi.n.P(r2)
            goto L95
        L8d:
            if (r2 != 0) goto L91
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
        L91:
            java.util.List r2 = p042bi.o.u(r2)
        L95:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            r6.<init>()
            java.util.Iterator r2 = r2.iterator()
        La0:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lde
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.apple.android.music.model.ArtworkVariantType r4 = (com.apple.android.music.model.ArtworkVariantType) r4
            java.lang.Object r8 = r5.get(r4)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Long r9 = r0.getPersistentId()
            if (r9 == 0) goto La0
            if (r8 == 0) goto La0
            int r10 = r8.length()
            if (r10 != 0) goto Lc2
            goto La0
        Lc2:
            long r9 = r9.longValue()
            java.lang.String r4 = com.apple.android.music.common.N.q(r9, r8, r4)
            oi.l<java.lang.String, java.lang.String> r8 = r1.f3205a
            java.lang.Object r4 = r8.invoke(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            if (r4 == 0) goto Lda
            int r4 = r4.length()
            if (r4 != 0) goto La0
        Lda:
            r6.add(r3)
            goto La0
        Lde:
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto Le5
        Le4:
            return
        Le5:
            r0.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto Lf1
            r1.getName()
        Lf1:
            r6.toString()
            Nj.r0 r1 = r11.libraryArtworkJob
            if (r1 == 0) goto Lfb
            r1.a(r7)
        Lfb:
            u3.a r1 = androidx.lifecycle.c0.a(r11)
            Nj.D r2 = r11.coroutineExceptionHandler
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k r3 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k
            r3.<init>(r6, r11, r0, r7)
            r0 = 2
            Nj.J0 r0 = Nj.C1699g.c(r1, r2, r7, r3, r0)
            r11.libraryArtworkJob = r0
            return
    }

    private static final androidx.lifecycle.H result_delegate$lambda$5(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r3) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g> r0 = r3.loadTrigger
            C9.k r1 = new C9.k
            r2 = 1
            r1.<init>(r3, r2)
            androidx.lifecycle.MediatorLiveData r3 = androidx.lifecycle.Transformations.b(r0, r1)
            return r3
    }

    private static final androidx.lifecycle.H result_delegate$lambda$5$lambda$4(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1, com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g r2) {
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$b r0 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.b.f39867a
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L13
            androidx.lifecycle.H r2 = r1.loadDataFromRepo()
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r1 = r1.selectedItemStateLiveData
            androidx.lifecycle.MediatorLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.e(r2, r1)
            return r1
        L13:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$a r0 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.a.f39866a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L2b
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getData()
            r2.<init>(r0)
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r1 = r1.selectedItemStateLiveData
            androidx.lifecycle.MediatorLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.e(r2, r1)
            return r1
        L2b:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    private static final Qj.InterfaceC1832g startLibraryStateMachine$lambda$19(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0) {
            Qj.x0 r0 = r0.getTrackDisplayItems()
            return r0
    }

    private static final Qj.x0 trackDisplayItems_delegate$lambda$14(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r4) {
            androidx.lifecycle.H r0 = r4.getResult()
            Qj.g r0 = androidx.lifecycle.C2916n.a(r0)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m
            r1.<init>(r0)
            F7.h r0 = new F7.h
            r2 = 0
            r0.<init>(r2)
            K.o r2 = Qj.C1844t.f16209a
            r3 = 2
            kotlin.jvm.internal.J.d(r3, r0)
            Qj.e r0 = Qj.C1844t.a(r1, r2, r0)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n r1 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n
            r1.<init>(r0, r4)
            Xj.c r0 = Nj.Y.f13596a
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r1, r0)
            u3.a r4 = androidx.lifecycle.c0.a(r4)
            Qj.w0 r1 = Qj.u0.a.a(r3)
            bi.x r2 = p042bi.x.f36258a
            Qj.l0 r4 = com.apple.android.music.library3.Q0.E(r0, r4, r1, r2)
            return r4
    }

    private static final boolean trackDisplayItems_delegate$lambda$14$lambda$11(kotlin.Pair r2, kotlin.Pair r3) {
            java.lang.String r0 = "<destruct>"
            kotlin.jvm.internal.l.g(r2, r0)
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.component1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.Object r2 = r2.component2()
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            java.lang.Object r1 = r3.component1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.Object r3 = r3.component2()
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r3
            if (r0 != r1) goto L26
            if (r2 != r3) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    private static final Qj.InterfaceC1832g trackListFlow_delegate$lambda$15(com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r11) {
            Qj.x0 r0 = r11.getTrackDisplayItems()
            java.lang.String r1 = "tracksFlow"
            kotlin.jvm.internal.l.g(r0, r1)
            E7.j r1 = new E7.j
            r2 = 3
            r3 = 0
            r1.<init>(r2, r3)
            Rj.k r0 = com.apple.android.music.library3.Q0.H(r0, r1)
            E7.l r1 = new E7.l
            r1.<init>(r0)
            u3.a r11 = androidx.lifecycle.c0.a(r11)
            T4.h r0 = new T4.h
            r0.<init>(r3, r11)
            T4.w r4 = new T4.w
            r4.<init>(r1, r0, r3)
            Qj.g r0 = T4.o0.a(r4)
            T4.i r1 = new T4.i
            r1.<init>(r2, r3)
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r0, r4)
            T4.u r4 = new T4.u
            r4.<init>(r0, r1, r3)
            Qj.m0 r0 = new Qj.m0
            r0.<init>(r4)
            T4.g r1 = new T4.g
            r4 = 0
            r1.<init>(r0, r4)
            T4.j r0 = new T4.j
            r4 = 2
            r0.<init>(r4, r3)
            Qj.y r4 = new Qj.y
            r4.<init>(r1, r0)
            T4.k r0 = new T4.k
            r0.<init>(r2, r3)
            Qj.v r1 = new Qj.v
            r1.<init>(r4, r0)
            Qj.v0 r6 = Qj.u0.a.f16219b
            r0 = 1
            Qj.t0 r1 = Qj.Z.a(r1, r0)
            int r2 = r1.f16212b
            Pj.a r3 = r1.f16213c
            Qj.o0 r8 = Qj.q0.a(r0, r2, r3)
            Uj.y r9 = Qj.q0.f16186a
            E5.c r0 = Qj.u0.a.f16218a
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L76
            Nj.I r0 = Nj.I.DEFAULT
            goto L78
        L76:
            Nj.I r0 = Nj.I.UNDISPATCHED
        L78:
            Qj.Y r5 = new Qj.Y
            r10 = 0
            Qj.g<T> r7 = r1.f16211a
            r5.<init>(r6, r7, r8, r9, r10)
            ei.e r1 = r1.f16214d
            Nj.J0 r11 = Nj.C1699g.b(r11, r1, r0, r5)
            Qj.k0 r0 = new Qj.k0
            r0.<init>(r8, r11)
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void addItemToEntities(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public final F9.a buildPlayFilter() {
            r8 = this;
            int r0 = r8.getLaunchMode()
            boolean r1 = r8.isShowOfflineContentOnly()
            F9.a r8 = r8.filterByEntity
            r2 = 0
            if (r8 == 0) goto L10
            int r3 = r8.f4104b
            goto L11
        L10:
            r3 = r2
        L11:
            r4 = 0
            if (r8 == 0) goto L18
            long r6 = r8.f4106d
            goto L19
        L18:
            r6 = r4
        L19:
            F9.a$b r8 = new F9.a$b
            r8.<init>()
            r8.f4110a = r1
            r1 = 1
            if (r0 != r1) goto L24
            r2 = r1
        L24:
            r8.f4114e = r2
            if (r3 <= 0) goto L30
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 <= 0) goto L30
            r8.f4111b = r3
            r8.f4113d = r6
        L30:
            F9.a r0 = new F9.a
            r0.<init>(r8)
            return r0
    }

    public com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd buildResyncQueryCmd() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void clearUpsellBanner() {
            r1 = this;
            Qj.j0<java.lang.String> r1 = r1._upsellBannerTitle
            r0 = 0
            r1.setValue(r0)
            return
    }

    public final void consumeAutoPlay() {
            r2 = this;
            F7.J<kotlin.Unit> r2 = r2.autoPlay
            z0.C0 r0 = r2.f3985a
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto Lb
            return
        Lb:
            z0.C0 r0 = r2.f3985a
            r1 = 0
            r0.setValue(r1)
            r0 = 1
            r2.f3986b = r0
            return
    }

    @Override // F7.q
    public com.apple.android.music.mediaapi.models.MediaEntity currentContainer() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            return r0
    }

    public final boolean dispatchContainer(D7.d r2) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            F7.x r1 = r1.libraryStateMachine
            boolean r1 = r1.a(r2)
            return r1
    }

    public java.lang.Object fetchLibraryAttributesFromSource(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r1) {
            r0 = this;
            java.lang.Object r0 = fetchLibraryAttributesFromSource$suspendImpl(r0, r1)
            return r0
    }

    public final Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.C3348b> getActionButtonState() {
            r0 = this;
            ai.k r0 = r0.actionButtonState$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.collection.mediaapi.viewmodel.C3348b getActionButtonState(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            Qj.x0 r2 = r1.getContainerState()
            java.lang.Object r2 = r2.getValue()
            B7.i r2 = (B7.i) r2
            B7.h r0 = r2.f961c
            if (r0 != 0) goto L10
            B7.h r0 = r2.f960b
        L10:
            com.apple.android.music.collection.mediaapi.viewmodel.b r1 = r1.actionButtonFor(r0)
            return r1
    }

    public p378s7.EnumC6282a getAppBarLayoutStyle() {
            r0 = this;
            s7.a r0 = p378s7.EnumC6282a.Stacked
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getArtworkColorScheme() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final F7.J<kotlin.Unit> getAutoPlay() {
            r0 = this;
            F7.J<kotlin.Unit> r0 = r0.autoPlay
            return r0
    }

    public final p220k7.d getClassicalHelper() {
            r0 = this;
            k7.d r0 = r0.classicalHelper
            return r0
    }

    public java.lang.String getCloudId() {
            r0 = this;
            java.lang.String r0 = r0.cloudId
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getColorScheme() {
            r0 = this;
            B7.e r0 = r0.headerState
            z0.C0 r0 = r0.f943d
            java.lang.Object r0 = r0.getValue()
            m7.f r0 = (p258m7.f) r0
            return r0
    }

    public final Qj.x0<B7.i> getContainerState() {
            r0 = this;
            F7.x r0 = r0.libraryStateMachine
            Qj.l0 r0 = r0.f4034i
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public T getData() {
            r0 = this;
            T extends com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.data
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> getErrorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r0 = r0.errorLiveData
            return r0
    }

    public final F9.a getFilterByEntity() {
            r0 = this;
            F9.a r0 = r0.filterByEntity
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getFilteredOutItemCount() {
            r0 = this;
            int r0 = r0.filteredOutItemCount
            return r0
    }

    public final Qj.x0<A7.a> getFooterData() {
            r0 = this;
            ai.k r0 = r0.footerData$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    public boolean getForceCacheReload() {
            r0 = this;
            boolean r0 = r0.forceCacheReload
            return r0
    }

    public final B7.e getHeaderState() {
            r0 = this;
            B7.e r0 = r0.headerState
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.String getHighlightedTrackId() {
            r0 = this;
            java.lang.String r0 = r0.highlightedTrackId
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f39845id
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Set<java.lang.Integer>> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r0 = r0.idsToIndex
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getItemAtPos(int r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getData()
            if (r1 == 0) goto L23
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto L23
            java.lang.String r0 = "tracks"
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L23
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L23
            java.lang.Object r1 = p042bi.n.W(r2, r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            return r1
        L23:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getItemById(java.lang.String r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L4d
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.getData()
            if (r1 == 0) goto L4d
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r2.idsToIndex
            if (r1 == 0) goto L4d
            java.lang.Object r3 = r1.get(r3)
            java.util.Set r3 = (java.util.Set) r3
            if (r3 == 0) goto L4d
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L4d
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            if (r2 == 0) goto L4d
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L4d
            java.lang.String r1 = "tracks"
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L4d
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L4d
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object r3 = p042bi.v.a0(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = p042bi.n.W(r3, r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            return r2
        L4d:
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.Set<java.lang.Integer> getItemIndexesById(java.lang.String r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L14
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.getData()
            if (r1 == 0) goto L14
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r2 = r2.idsToIndex
            if (r2 == 0) goto L14
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            return r2
        L14:
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getItemPreviewed() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getLaunchMode() {
            r0 = this;
            int r0 = r0.launchMode
            return r0
    }

    @Override // F7.q
    public kotlin.Pair<java.lang.Integer, java.lang.Integer> getLibraryItemCounts() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getData()
            kotlin.Pair r1 = r1.getLibraryItemCounts(r0)
            return r1
    }

    public abstract kotlin.Pair<java.lang.Integer, java.lang.Integer> getLibraryItemCounts(com.apple.android.music.mediaapi.models.MediaEntity r1);

    public final com.apple.android.music.figarometrics.events.PageRenderEvent getMetricsPageRenderEvent() {
            r0 = this;
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r0.metricsPageRenderEvent
            return r0
    }

    public final Qj.x0<D7.e> getNowPlaying() {
            r0 = this;
            ai.k r0 = r0.nowPlaying$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Long getPersistentId() {
            r0 = this;
            java.lang.Long r0 = r0.persistentId
            return r0
    }

    public final E7.i getPlaybackHelper() {
            r0 = this;
            E7.i r0 = r0.playbackHelper
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getPreviewPlaybackItem() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    public final Qj.x0<D7.f> getQueueCapabilityState() {
            r0 = this;
            Qj.x0<D7.f> r0 = r0.queueCapabilityState
            return r0
    }

    public final java.lang.String getRecommendationId() {
            r0 = this;
            java.lang.String r0 = r0.recommendationId
            return r0
    }

    public final androidx.lifecycle.H<kotlin.Pair<T, java.util.Set<java.lang.String>>> getResult() {
            r0 = this;
            ai.k r0 = r0.result$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.H r0 = (androidx.lifecycle.H) r0
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getSearchItemPos(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSearchResultItems() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public final java.util.Set<java.lang.String> getSelectedItemIds() {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.selectedItemIds
            return r0
    }

    public final androidx.lifecycle.H<java.util.Set<java.lang.String>> getSelectedTrackIds() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r0.selectedItemStateLiveData
            return r0
    }

    public boolean getShouldSyncPlaylistToCloud() {
            r0 = this;
            boolean r0 = r0.shouldSyncPlaylistToCloud
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestedSongsImpressionData() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract int getTrackCount(T r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2);

    public final Qj.InterfaceC1832g<androidx.paging.W<D7.p>> getTrackListFlow() {
            r0 = this;
            ai.k r0 = r0.trackListFlow$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.g r0 = (Qj.InterfaceC1832g) r0
            return r0
    }

    public final Qj.x0<java.util.Map<java.lang.String, D7.u>> getTrackStates() {
            r0 = this;
            F7.x r0 = r0.libraryStateMachine
            Qj.l0 r0 = r0.f4031f
            return r0
    }

    public final Qj.x0<java.lang.String> getUpsellBannerTitle() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.upsellBannerTitle
            return r0
    }

    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // F7.q
    public boolean hasNetworkConnection() {
            r0 = this;
            boolean r0 = r0.getHasNetworkConnection()
            return r0
    }

    public abstract boolean hasPlayableTracks(T r1);

    public final boolean hasValidData() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getData()
            if (r1 == 0) goto Lb
            java.lang.String r1 = r1.getId()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0 = 1
            if (r1 == 0) goto L18
            int r1 = r1.length()
            if (r1 != 0) goto L16
            goto L18
        L16:
            r1 = 0
            goto L19
        L18:
            r1 = r0
        L19:
            r1 = r1 ^ r0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void invalidateOptionsMenu() {
            r0 = this;
            return
    }

    public final Qj.x0<java.lang.Boolean> isAddMusicMode() {
            r0 = this;
            ai.k r0 = r0.isAddMusicMode$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    public boolean isAutomaticPlay() {
            r0 = this;
            boolean r0 = r0.isAutomaticPlay
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isContainerSelected() {
            r0 = this;
            boolean r0 = r0.isContainerSelected
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(long r5) {
            r4 = this;
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 != 0) goto L7
            goto L11
        L7:
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L28
        L11:
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 != 0) goto L18
            goto L28
        L18:
            long r0 = r0.longValue()
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L28
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getData()
            if (r4 == 0) goto L28
            r4 = 1
            return r4
        L28:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = r4.getId()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L11
            int r0 = r0.length()
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            if (r5 == 0) goto L1d
            int r3 = r5.length()
            if (r3 != 0) goto L1b
            goto L1d
        L1b:
            r3 = r2
            goto L1e
        L1d:
            r3 = r1
        L1e:
            if (r0 != 0) goto L33
            if (r3 != 0) goto L33
            java.lang.String r0 = r4.getId()
            boolean r5 = kotlin.jvm.internal.l.c(r0, r5)
            if (r5 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getData()
            if (r4 == 0) goto L33
            return r1
        L33:
            return r2
    }

    public abstract /* synthetic */ java.lang.Boolean isDirectlyRelatedContent(java.lang.String r1);

    public final Qj.x0<java.lang.Boolean> isPageSettled() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isPageSettled
            return r0
    }

    public boolean isPlayableOnLoad() {
            r0 = this;
            boolean r0 = r0.isPlayableOnLoad
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isShowOfflineContentOnly() {
            r0 = this;
            boolean r0 = r0.isShowOfflineContentOnly
            return r0
    }

    public final boolean isTrackBlockedOffline(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "trackId"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.x0 r1 = r1.getTrackStates()
            java.lang.Object r1 = r1.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r1 = r1.get(r2)
            D7.u r1 = (D7.u) r1
            boolean r2 = r1 instanceof D7.u.a
            if (r2 == 0) goto L1e
            D7.u$a r1 = (D7.u.a) r1
            boolean r1 = r1.f2751f
            return r1
        L1e:
            D7.u$b r2 = D7.u.b.f2752a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto L2f
            if (r1 != 0) goto L29
            goto L2f
        L29:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L2f:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isUserCreatedPlaylist() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // F7.q
    public int launchMode() {
            r0 = this;
            int r0 = r0.getLaunchMode()
            return r0
    }

    public abstract androidx.lifecycle.H<T> loadDataFromRepo();

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent() {
            r0 = this;
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r0.metricsPageRenderEvent
            return r0
    }

    public abstract /* synthetic */ void onCollectionAddedToMediaLibrary();

    public void onContainerDownloadsSettled() {
            r0 = this;
            return
    }

    public /* bridge */ /* synthetic */ void onContainerFavoriteUpdated(int r1) {
            r0 = this;
            return
    }

    public void onContainerOfflineRemoved() {
            r0 = this;
            return
    }

    public void onContainerRemovedFromLibrary(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public final void onNetworkConnectionChanged() {
            r2 = this;
            boolean r0 = r2.getHasNetworkConnection()
            r2.updateNetworkConnectionStatus()
            boolean r1 = r2.getHasNetworkConnection()
            if (r1 != r0) goto Le
            return
        Le:
            r2.refreshHeaderAndArtwork()
            F7.x r2 = r2.libraryStateMachine
            r2.getClass()
            F7.s r0 = new F7.s
            r1 = 0
            r0.<init>(r2, r1)
            r1 = 0
            F7.K r2 = r2.f4030e
            r2.a(r1, r0)
            return
    }

    public void onPageDataSourceInitiated() {
            r11 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getData()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.Long r0 = r0.getPersistentId()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r11.setPersistentId(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getData()
            if (r0 == 0) goto L19
            r0.getId()
        L19:
            r11.getPersistentId()
            r11.getLaunchMode()
            F7.x r0 = r11.libraryStateMachine
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.getData()
            int r3 = r11.getLaunchMode()
            java.lang.Long r4 = r11.getPersistentId()
            E7.g r5 = r0.f4028c
            r5.getClass()
            r5 = 1
            if (r3 != r5) goto L40
            if (r2 == 0) goto L40
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r2.getLibraryAttributes()
            if (r6 == 0) goto L40
            r6.setInMyLibrary(r5)
        L40:
            E7.g r6 = r0.f4028c
            r6.getClass()
            r6 = 0
            if (r2 == 0) goto Lbc
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r2.getLibraryAttributes()
            if (r7 == 0) goto Lbc
            boolean r7 = r7.getInMyLibrary()
            if (r7 != r5) goto Lbc
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r2.getLibraryAttributes()
            if (r7 == 0) goto Lbc
            boolean r7 = r7.isDownloaded()
            if (r7 != 0) goto Lbc
            if (r4 == 0) goto Lbc
            r7 = 0
            long r9 = r4.longValue()
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 == 0) goto Lbc
            com.apple.android.music.model.CollectionItemView r4 = r2.toCollectionItemView(r1, r6)
            boolean r7 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r7 == 0) goto L77
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            goto L78
        L77:
            r4 = r1
        L78:
            boolean r4 = com.apple.android.music.download.controller.a.n(r4)
            if (r4 == 0) goto Lbc
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r2.getLibraryAttributes()
            if (r4 == 0) goto L88
            r7 = 2
            r4.setActionButtonState(r7)
        L88:
            r0.l = r5
            E7.s r4 = E7.s.f3251a
            t8.d r5 = p398t8.d.START
            r4.getClass()
            E7.s.a(r2, r5)
            r0.k()
            java.util.Map r4 = r2.getRelationships()
            if (r4 == 0) goto Lac
            java.lang.String r5 = "tracks"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto Lac
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto Lad
        Lac:
            r4 = r1
        Lad:
            if (r4 != 0) goto Lb0
            goto Lbc
        Lb0:
            int r5 = r4.length
            r7 = r6
        Lb2:
            if (r7 >= r5) goto Lbc
            r8 = r4[r7]
            r0.f(r8)
            int r7 = r7 + 1
            goto Lb2
        Lbc:
            E7.r r4 = r0.f4029d
            if (r2 == 0) goto Lc5
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r2.getLibraryAttributes()
            goto Lc6
        Lc5:
            r5 = r1
        Lc6:
            Nj.J0 r7 = r4.f3250f
            if (r7 == 0) goto Lcd
            r7.a(r1)
        Lcd:
            E7.q r7 = new E7.q
            r7.<init>(r4, r5, r1)
            u3.a r5 = r4.f3245a
            r8 = 3
            Nj.J0 r1 = Nj.C1699g.c(r5, r1, r1, r7, r8)
            r4.f3250f = r1
            E7.g r1 = r0.f4028c
            r1.getClass()
            B7.g r1 = E7.g.c(r2, r3)
            r0.h(r1)
            if (r2 == 0) goto Led
            boolean r6 = r2.isFavorite()
        Led:
            r0.i(r6)
            r0.e()
            if (r2 == 0) goto Lf8
            r2.getId()
        Lf8:
            if (r2 == 0) goto L103
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.getLibraryAttributes()
            if (r0 == 0) goto L103
            r0.getInMyLibrary()
        L103:
            r11.publishContainerState()
            r11.resolveLibraryArtworkIfNeeded()
            return
    }

    public final void onTabletChanged(boolean r2) {
            r1 = this;
            boolean r0 = r1.isTablet
            if (r0 != r2) goto L5
            return
        L5:
            r1.isTablet = r2
            r1.publishHeader()
            return
    }

    public abstract /* synthetic */ java.lang.Object onTrackAddedToLibrary(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, kotlin.coroutines.Continuation r3);

    public void onTracksOfflineRemoved(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void onTracksRemovedFromLibrary(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public final void onUpsellBannerClick() {
            r4 = this;
            boolean r4 = p202ja.C5107c.e()
            int r0 = p202ja.a1.b()
            if (r0 <= 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r4 != 0) goto L25
            if (r0 == 0) goto L12
            goto L25
        L12:
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r1 = "subscribe"
            java.lang.String r2 = ""
            java.lang.String r3 = "banner"
            r0.<init>(r1, r2, r3)
            r4.f(r0)
            return
        L25:
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.commerce.events.ShowStorePageEvent r0 = new com.apple.android.music.commerce.events.ShowStorePageEvent
            r0.<init>()
            r4.f(r0)
            return
    }

    public final T peekAutoPlay() {
            r1 = this;
            Qj.x0<java.lang.Boolean> r0 = r1.isPageSettled
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L26
            F7.J<kotlin.Unit> r0 = r1.autoPlay
            z0.C0 r0 = r0.f3985a
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L19
            goto L26
        L19:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getData()
            if (r0 == 0) goto L26
            boolean r1 = r1.hasPlayableTracks(r0)
            if (r1 == 0) goto L26
            return r0
        L26:
            r1 = 0
            return r1
    }

    public void playInAddMusicMode() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void postError(com.apple.android.music.collection.mediaapi.viewmodel.i r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r1 = r1.errorLiveData
            r1.postValue(r2)
            return
    }

    public final void reRegisterDownloadListener(Dh.b<p398t8.c, java.lang.Boolean> r3) {
            r2 = this;
            F7.x r2 = r2.libraryStateMachine
            if (r3 != 0) goto L8
            r2.getClass()
            return
        L8:
            java.util.concurrent.ConcurrentHashMap$KeySetView<t8.c, java.lang.Boolean> r2 = r2.f4036k
            r2.size()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r2.next()
            t8.c r0 = (p398t8.c) r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r3.a(r1, r0)
            goto L11
        L23:
            return
    }

    public void reconcileFromResync(T r2) {
            r1 = this;
            java.lang.String r0 = "fresh"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setData(r2)
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L1d
            java.lang.String r0 = "tracks"
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L1d
            java.util.Map r2 = r2.getIdsToIndex()
            goto L1e
        L1d:
            r2 = 0
        L1e:
            r1.idsToIndex = r2
            return
    }

    public final void recordPageResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            r1 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.j0<java.lang.Boolean> r1 = r1._isPageSettled
            boolean r2 = r2.isCommandCompleted()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r2)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshData() {
            r2 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g> r0 = r2.loadTrigger
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$a r1 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.a.f39866a
            r0.postValue(r1)
            r2.publishFooter()
            r2.publishActionButton()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshState() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r1.selectedItemStateLiveData
            java.util.Set<java.lang.String> r1 = r1.selectedItemIds
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.R0(r1)
            r0.postValue(r1)
            return
    }

    @Override // F7.q
    public void reloadData() {
            r1 = this;
            r0 = 0
            r1.reloadData(r0)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void reloadData(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g> r0 = r0.loadTrigger
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$b r1 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g.b.f39867a
            r0.postValue(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
            r5 = this;
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r5.buildResyncQueryCmd()
            if (r0 != 0) goto La
            r5.reloadData()
            return
        La:
            Nj.r0 r1 = r5.cloudResyncJob
            r2 = 0
            if (r1 == 0) goto L12
            r1.a(r2)
        L12:
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Nj.D r3 = r5.coroutineExceptionHandler
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$j r4 = new com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$j
            r4.<init>(r0, r5, r2)
            r0 = 2
            Nj.J0 r0 = Nj.C1699g.c(r1, r3, r2, r4, r0)
            r5.cloudResyncJob = r0
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void removeItemFromEntities(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, boolean r3) {
            r0 = this;
            java.lang.String r2 = "item"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.refreshData()
            return
    }

    public final void setAddMusicMode(boolean r3) {
            r2 = this;
            Qj.j0 r2 = r2.get_isAddMusicMode()
        L4:
            java.lang.Object r0 = r2.getValue()
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L4
            return
    }

    public void setAutomaticPlay(boolean r1) {
            r0 = this;
            r0.isAutomaticPlay = r1
            return
    }

    public void setCloudId(java.lang.String r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setContainerSelected(boolean r1) {
            r0 = this;
            r0.isContainerSelected = r1
            return
    }

    public void setData(T r10) {
            r9 = this;
            if (r10 == 0) goto L58
            java.util.Map r0 = r10.getRelationships()
            if (r0 == 0) goto L58
            java.lang.String r1 = "tracks"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L58
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r0.getEntities()
            if (r1 != 0) goto L19
            goto L58
        L19:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L21:
            r6 = 0
            if (r5 >= r3) goto L46
            r7 = r1[r5]
            java.lang.String r8 = r7.getId()
            if (r8 == 0) goto L43
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r7.getAttributes()
            if (r8 == 0) goto L36
            java.lang.String r6 = r8.getName()
        L36:
            if (r6 == 0) goto L43
            int r6 = r7.getContentType()
            r8 = 35
            if (r6 == r8) goto L43
            r2.add(r7)
        L43:
            int r5 = r5 + 1
            goto L21
        L46:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r4]
            java.lang.Object[] r1 = r2.toArray(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            r0.setEntities(r1)
            java.util.LinkedHashMap r1 = C9.G.h(r1, r6)
            r0.setIdsToIndex(r1)
        L58:
            r9.data = r10
            return
    }

    public final void setFilterByEntity(F9.a r1) {
            r0 = this;
            r0.filterByEntity = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setFilteredOutItemCount(int r1) {
            r0 = this;
            r0.filteredOutItemCount = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setForceCacheReload(boolean r1) {
            r0 = this;
            r0.forceCacheReload = r1
            return
    }

    public void setHighlightedTrackId(java.lang.String r1) {
            r0 = this;
            r0.highlightedTrackId = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f39845id = r1
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }

    public final void setItemPreviewed(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setLaunchMode(int r1) {
            r0 = this;
            r0.launchMode = r1
            return
    }

    public final void setMetricsPageRenderEvent(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.metricsPageRenderEvent = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setOfflineBannerVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.offlineBannerVisibleLiveData
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.postValue(r1)
            return
    }

    public void setPersistentId(java.lang.Long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public void setPlayableOnLoad(boolean r1) {
            r0 = this;
            r0.isPlayableOnLoad = r1
            return
    }

    public final void setRecommendationId(java.lang.String r1) {
            r0 = this;
            r0.recommendationId = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShouldSyncPlaylistToCloud(boolean r1) {
            r0 = this;
            r0.shouldSyncPlaylistToCloud = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShowOfflineContentOnly(boolean r1) {
            r0 = this;
            r0.isShowOfflineContentOnly = r1
            return
    }

    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public final void startLibraryStateMachine() {
            r5 = this;
            F7.x r0 = r5.libraryStateMachine
            F7.g r1 = new F7.g
            r2 = 0
            r1.<init>(r5, r2)
            r0.getClass()
            boolean r5 = r0.f4039o
            if (r5 == 0) goto L10
            return
        L10:
            r5 = 1
            r0.f4039o = r5
            F7.D r5 = new F7.D
            r2 = 0
            r5.<init>(r1, r0, r2)
            u3.a r1 = r0.f4026a
            r3 = 3
            Nj.C1699g.c(r1, r2, r2, r5, r3)
            F7.E r5 = new F7.E
            r5.<init>(r0, r2)
            Qj.b0 r3 = new Qj.b0
            Qj.b r4 = r0.f4037m
            r3.<init>(r4, r5)
            com.apple.android.music.library3.Q0.B(r3, r1)
            E7.r r5 = r0.f4029d
            Qj.k0 r5 = r5.f3249e
            F7.F r3 = new F7.F
            r3.<init>(r0, r2)
            Qj.b0 r0 = new Qj.b0
            r0.<init>(r5, r3)
            com.apple.android.music.library3.Q0.B(r0, r1)
            return
    }

    public final java.lang.Integer trackPositionOf(D7.s r2) {
            r1 = this;
            java.lang.String r0 = "rowId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r2.f2742a
            java.util.Set r1 = r1.getItemIndexesById(r0)
            if (r1 == 0) goto L18
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            int r2 = r2.f2743b
            java.lang.Object r1 = p042bi.v.Y(r1, r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            return r1
        L18:
            r1 = 0
            return r1
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> tracksOfGroup(java.util.List<D7.s> r3) {
            r2 = this;
            java.lang.String r0 = "rowIds"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L10:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r3.next()
            D7.s r1 = (D7.s) r1
            java.lang.Integer r1 = r2.trackPositionOf(r1)
            if (r1 == 0) goto L2b
            int r1 = r1.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.getItemAtPos(r1)
            goto L2c
        L2b:
            r1 = 0
        L2c:
            if (r1 == 0) goto L10
            r0.add(r1)
            goto L10
        L32:
            return r0
    }

    public abstract A7.a transformToFooter(T r1);

    public abstract B7.d transformToHeaderMetadata(T r1);

    public abstract java.util.List<D7.h> transformToTrackList(T r1);

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateCollectionPageExtraSection() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemAtPosition(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.refreshData()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean updateItemInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.refreshData()
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemInViewModelWhenRemovedFromLibrary(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.refreshData()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemWithDownloadStateInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.refreshData()
            return
    }

    public void updatePreviewPlayProgress(float r4) {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.itemPreviewed
            if (r0 == 0) goto L57
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto Lb
            goto Lc
        Lb:
            r1 = r4
        Lc:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L1d
            r2 = 100
            float r2 = (float) r2
            float r1 = r1 / r2
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setPreviewProgress(r1)
        L1d:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L44
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.itemPreviewed
            if (r4 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L32
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.setPreviewPlaying(r0)
        L32:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.itemPreviewed
            if (r4 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L44
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r4.setPreviewProgress(r0)
        L44:
            Qj.x0 r4 = r3.isAddMusicMode()
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L57
            r3.refreshData()
        L57:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updatePreviewPlaybackItem(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    public void withArguments(android.os.Bundle r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            if (r1 == 0) goto Ld
            java.lang.String r3 = "adamId"
            java.lang.String r3 = r1.getString(r3)
            goto Le
        Ld:
            r3 = 0
        Le:
            r4 = 0
            if (r1 == 0) goto L19
            java.lang.String r6 = "medialibrary_pid"
            long r6 = r1.getLong(r6, r4)
            goto L1a
        L19:
            r6 = r4
        L1a:
            if (r1 == 0) goto L23
            java.lang.String r8 = "url"
            java.lang.String r8 = r1.getString(r8)
            goto L24
        L23:
            r8 = 0
        L24:
            if (r1 == 0) goto L2d
            java.lang.String r9 = "cloudUId"
            java.lang.String r9 = r1.getString(r9)
            goto L2e
        L2d:
            r9 = 0
        L2e:
            r10 = 0
            if (r1 == 0) goto L38
            java.lang.String r11 = "launchMode"
            int r11 = r1.getInt(r11, r10)
            goto L39
        L38:
            r11 = r10
        L39:
            if (r1 == 0) goto L42
            java.lang.String r12 = "repo_cache_reload"
            boolean r12 = r1.getBoolean(r12)
            goto L43
        L42:
            r12 = r10
        L43:
            if (r1 == 0) goto L4c
            java.lang.String r13 = "intent_key_library_downloaded_music"
            boolean r13 = r1.getBoolean(r13)
            goto L4d
        L4c:
            r13 = r10
        L4d:
            if (r1 == 0) goto L56
            java.lang.String r14 = "playableOnLoad"
            boolean r14 = r1.getBoolean(r14)
            goto L57
        L56:
            r14 = r10
        L57:
            if (r1 == 0) goto L60
            java.lang.String r15 = "highlightItemId"
            java.lang.String r15 = r1.getString(r15)
            goto L61
        L60:
            r15 = 0
        L61:
            if (r1 == 0) goto L69
            java.lang.String r2 = "intent_key_automatic_play"
            boolean r10 = r1.getBoolean(r2, r10)
        L69:
            if (r1 == 0) goto L72
            java.lang.String r2 = "KEY_RECOMMENDATION_ID"
            java.lang.String r2 = r1.getString(r2)
            goto L73
        L72:
            r2 = 0
        L73:
            r16 = r4
            if (r1 == 0) goto L82
            java.lang.String r4 = "intent_key_filter_by_entity"
            java.lang.Class<F9.a> r5 = F9.a.class
            java.lang.Object r1 = p352r2.b.a(r1, r4, r5)
            F9.a r1 = (F9.a) r1
            goto L83
        L82:
            r1 = 0
        L83:
            int r4 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r4 != 0) goto L8b
            java.lang.String r3 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.d(r8, r3)
        L8b:
            r0.setId(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            r0.setPersistentId(r3)
            r0.setCloudId(r9)
            r0.setUrl(r8)
            r0.setLaunchMode(r11)
            r0.setForceCacheReload(r12)
            r0.setShowOfflineContentOnly(r13)
            r0.setPlayableOnLoad(r14)
            r0.setHighlightedTrackId(r15)
            r0.filterByEntity = r1
            F7.J<kotlin.Unit> r1 = r0.autoPlay
            kotlin.Unit r3 = kotlin.Unit.f62964a
            if (r10 == 0) goto Lb3
            goto Lb4
        Lb3:
            r3 = 0
        Lb4:
            boolean r4 = r1.f3986b
            if (r4 != 0) goto Lbd
            z0.C0 r1 = r1.f3985a
            r1.setValue(r3)
        Lbd:
            r0.recommendationId = r2
            boolean r1 = r0.isShowOfflineContentOnly()
            if (r1 == 0) goto Lcd
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.offlineBannerVisibleLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.postValue(r2)
            goto Ld4
        Lcd:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.offlineBannerVisibleLiveData
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.postValue(r2)
        Ld4:
            r0.getLaunchMode()
            r0.getHighlightedTrackId()
            return
    }
}
